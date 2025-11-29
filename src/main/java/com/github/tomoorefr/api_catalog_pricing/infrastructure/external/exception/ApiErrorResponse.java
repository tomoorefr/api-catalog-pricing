package com.github.tomoorefr.api_catalog_pricing.infrastructure.external.exception;

import java.time.LocalDateTime;

public record ApiErrorResponse(String code, String message, LocalDateTime timestamp, String path) {
}
