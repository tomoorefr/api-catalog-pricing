package com.github.tomoorefr.api_catalog_pricing.presentation.exception;

import java.time.LocalDateTime;

public record ErrorResponse(String code,
                            String message,
                            LocalDateTime timestamp,
                            String path) {
    public ErrorResponse(String code, String message, String path) {
        this(code, message, LocalDateTime.now(), path);
    }

}
