package com.example.urlshortener.domain.port.in;

public interface UrlUseCase {
    String shortenUrl(String originalUrl);
    String getOriginalUrl(String shortId);
}