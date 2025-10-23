package com.example.urlshortener.domain.model;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UrlMapping {

    private Long id;
    private String originalUrl;
    private String shortUrlIdentifier;
    private LocalDateTime createdAt;

    public UrlMapping(String originalUrl) {
        this.originalUrl = originalUrl;
        this.createdAt = LocalDateTime.now();
    }
}