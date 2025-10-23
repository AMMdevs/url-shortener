package com.example.urlshortener.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

@Data
public class UrlRequest {
    @NotEmpty(message = "URL cannot be empty")
    @URL(message = "URL must be valid")
    private String originalUrl;
}
