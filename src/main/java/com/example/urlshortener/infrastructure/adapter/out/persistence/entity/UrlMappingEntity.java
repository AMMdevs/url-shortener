package com.example.urlshortener.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "url_mapping", indexes = {
        @Index(name = "idx_short_id", columnList = "shortUrlIdentifier"),
        @Index(name = "idx_original_url", columnList = "originalUrl")
})
@Getter
@Setter
@NoArgsConstructor
public class UrlMappingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 2048)
    private String originalUrl;

    @Column(unique = true)
    private String shortUrlIdentifier;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}