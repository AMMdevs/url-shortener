package com.example.urlshortener.infrastructure.adapter.out.persistence.mapper;

import com.example.urlshortener.domain.model.UrlMapping;
import com.example.urlshortener.infrastructure.adapter.out.persistence.entity.UrlMappingEntity;
import org.springframework.stereotype.Component;

@Component
public class UrlPersistenceMapper {

    public UrlMappingEntity toEntity(UrlMapping domain) {
        if (domain == null) return null;
        UrlMappingEntity entity = new UrlMappingEntity();
        entity.setId(domain.getId());
        entity.setOriginalUrl(domain.getOriginalUrl());
        entity.setShortUrlIdentifier(domain.getShortUrlIdentifier());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }

    public UrlMapping toDomain(UrlMappingEntity entity) {
        if (entity == null) return null;
        UrlMapping domain = new UrlMapping();
        domain.setId(entity.getId());
        domain.setOriginalUrl(entity.getOriginalUrl());
        domain.setShortUrlIdentifier(entity.getShortUrlIdentifier());
        domain.setCreatedAt(entity.getCreatedAt());
        return domain;
    }
}