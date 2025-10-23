package com.example.urlshortener.config;

import com.example.urlshortener.domain.port.in.*;
import com.example.urlshortener.domain.port.out.UrlRepositoryPort;
import com.example.urlshortener.domain.service.UrlShortenerService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public UrlUseCase urlUseCase(UrlRepositoryPort urlRepositoryPort) {
        return new UrlShortenerService(urlRepositoryPort);
    }
}