package com.example.urlshortener.infrastructure.adapter.in.web;

import com.example.urlshortener.domain.port.in.UrlUseCase;
import com.example.urlshortener.infrastructure.adapter.in.web.dto.UrlRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UrlShortenerControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UrlUseCase urlUseCase;

    private String knownShortId;
    private final String knownOriginalUrl = "https://www.google.com";

    @BeforeEach
    void setUp() {
        this.knownShortId = urlUseCase.shortenUrl(knownOriginalUrl);
    }

    @Test
    void testShortenEndpoint() throws Exception {
        String newOriginalUrl = "https://www.ecosia.org";
        UrlRequest request = new UrlRequest();
        request.setOriginalUrl(newOriginalUrl);

        mockMvc.perform(post("/api/shorten")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shortUrl", startsWith("http://localhost:80/2")));
    }

    @Test
    void testRedirectEndpoint() throws Exception {
        mockMvc.perform(get("/" + knownShortId))
                .andExpect(status().isFound())
                .andExpect(header().string("Location", knownOriginalUrl));
    }

    @Test
    void testResolveNonExistentId() throws Exception {
        mockMvc.perform(get("/nonexistent-id"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testShortenWithInvalidUrl() throws Exception {
        UrlRequest request = new UrlRequest();
        request.setOriginalUrl("not-valid-url");

        mockMvc.perform(post("/api/shorten")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}
