package com.example.urlshortener.infrastructure.adapter.out.persistence;

import com.example.urlshortener.domain.model.UrlMapping;
import com.example.urlshortener.domain.port.out.UrlRepositoryPort;
import com.example.urlshortener.infrastructure.adapter.out.persistence.entity.UrlMappingEntity;
import com.example.urlshortener.infrastructure.adapter.out.persistence.mapper.UrlPersistenceMapper;
import com.example.urlshortener.infrastructure.adapter.out.persistence.repository.SpringDataUrlRepository;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class JpaUrlRepositoryAdapter implements UrlRepositoryPort {

    private final SpringDataUrlRepository jpaRepository;
    private final UrlPersistenceMapper mapper;

    public JpaUrlRepositoryAdapter(SpringDataUrlRepository jpaRepository, UrlPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public UrlMapping save(UrlMapping urlMapping) {
        UrlMappingEntity entity = mapper.toEntity(urlMapping);
        UrlMappingEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<UrlMapping> findByShortUrlIdentifier(String shortId) {
        return jpaRepository.findByShortUrlIdentifier(shortId)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<UrlMapping> findByOriginalUrl(String originalUrl) {
        return jpaRepository.findByOriginalUrl(originalUrl)
                .map(mapper::toDomain);
    }
}
