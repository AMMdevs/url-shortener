package com.example.urlshortener.infrastructure.adapter.out.persistence.repository;

import com.example.urlshortener.infrastructure.adapter.out.persistence.entity.UrlMappingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpringDataUrlRepository extends JpaRepository<UrlMappingEntity, Long> {

    Optional<UrlMappingEntity> findByShortUrlIdentifier(String shortUrlIdentifier);
    Optional<UrlMappingEntity> findByOriginalUrl(String originalUrl);
}