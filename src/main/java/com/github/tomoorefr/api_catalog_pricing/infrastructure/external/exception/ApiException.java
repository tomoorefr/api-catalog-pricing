package com.github.tomoorefr.api_catalog_pricing.infrastructure.external.exception;

import org.springframework.http.HttpStatus;

public class ApiException extends RuntimeException {

    private final HttpStatus httpStatus;
    private final ApiErrorResponse errorResponse;

    public ApiException(HttpStatus httpStatus, ApiErrorResponse errorResponse) {
        super(errorResponse.message());
        this.httpStatus = httpStatus;
        this.errorResponse = errorResponse;
    }

    public ApiErrorResponse getErrorResponse() {
        return errorResponse;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

}
