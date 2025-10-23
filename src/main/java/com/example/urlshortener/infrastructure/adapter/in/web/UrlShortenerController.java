package com.example.urlshortener.infrastructure.adapter.in.web;

import com.example.urlshortener.domain.port.in.UrlUseCase;
import com.example.urlshortener.infrastructure.adapter.in.web.dto.UrlRequest;
import com.example.urlshortener.infrastructure.adapter.in.web.dto.UrlResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

@RestController
public class UrlShortenerController {

    private final UrlUseCase urlUseCase;

    public UrlShortenerController(UrlUseCase urlUseCase) {
        this.urlUseCase = urlUseCase;
    }

    @PostMapping("/api/shorten")
    public ResponseEntity<UrlResponse> shortenUrl(@Valid @RequestBody UrlRequest urlRequest, HttpServletRequest request) {
        String shortId = urlUseCase.shortenUrl(urlRequest.getOriginalUrl());
        String shortUrl = buildBaseUrl(request) + "/" + shortId;
        return ResponseEntity.ok(new UrlResponse(shortUrl));
    }

    @GetMapping("/{shortId}")
    public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String shortId) throws URISyntaxException {
        String originalUrl = urlUseCase.getOriginalUrl(shortId);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(new URI(originalUrl));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    private String buildBaseUrl(HttpServletRequest request) {
        return request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort();
    }
}