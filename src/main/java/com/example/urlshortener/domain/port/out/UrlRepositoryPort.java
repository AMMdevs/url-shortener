package com.example.urlshortener.domain.port.out;

import com.example.urlshortener.domain.model.UrlMapping;
import java.util.Optional;

public interface UrlRepositoryPort {
    UrlMapping save(UrlMapping urlMapping);
    Optional<UrlMapping> findByShortUrlIdentifier(String shortId);
    Optional<UrlMapping> findByOriginalUrl(String originalUrl);
}