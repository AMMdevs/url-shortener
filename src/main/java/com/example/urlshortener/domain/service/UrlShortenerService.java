package com.example.urlshortener.domain.service;

import com.example.urlshortener.domain.exception.UrlNotFoundException;
import com.example.urlshortener.domain.model.UrlMapping;
import com.example.urlshortener.domain.port.in.UrlUseCase;
import com.example.urlshortener.domain.port.out.UrlRepositoryPort;
import com.example.urlshortener.domain.util.Base62;

import java.util.Optional;

public class UrlShortenerService implements UrlUseCase {

    private final UrlRepositoryPort urlRepositoryPort;

    public UrlShortenerService(UrlRepositoryPort urlRepositoryPort) {
        this.urlRepositoryPort = urlRepositoryPort;
    }

    @Override
    public String shortenUrl(String originalUrl) {
        Optional<UrlMapping> existing = urlRepositoryPort.findByOriginalUrl(originalUrl);
        if (existing.isPresent()) {
            return existing.get().getShortUrlIdentifier();
        }

        UrlMapping newMapping = new UrlMapping(originalUrl);
        UrlMapping savedMapping = urlRepositoryPort.save(newMapping);

        String shortId = Base62.encode(savedMapping.getId());
        savedMapping.setShortUrlIdentifier(shortId);
        urlRepositoryPort.save(savedMapping);

        return shortId;
    }

    @Override
    public String getOriginalUrl(String shortId) {
        return urlRepositoryPort.findByShortUrlIdentifier(shortId)
                .map(UrlMapping::getOriginalUrl)
                .orElseThrow(() -> new UrlNotFoundException("URL not found for identifier: " + shortId));
    }
}
