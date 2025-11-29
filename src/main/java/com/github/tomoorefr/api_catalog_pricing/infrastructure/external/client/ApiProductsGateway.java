package com.github.tomoorefr.api_catalog_pricing.infrastructure.external.client;

import com.github.tomoorefr.api_catalog_pricing.infrastructure.external.exception.ApiErrorResponse;
import com.github.tomoorefr.api_catalog_pricing.infrastructure.external.exception.ApiException;
import com.github.tomoorefr.api_catalog_pricing.mock.MockProduct;
import com.github.tomoorefr.api_catalog_pricing.mock.MockProductsResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ApiProductsGateway {

    private static final Logger logger = LoggerFactory.getLogger(ApiProductsGateway.class);

    private final WebClient mockApiProductsWebClient;

    public ApiProductsGateway(WebClient mockApiProductsWebClient) {
        this.mockApiProductsWebClient = mockApiProductsWebClient;
    }

    public MockProductsResponse getProducts(int page, int pageSize) {
        final var path = "/api/mock-products";
        return mockApiProductsWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(path)
                        .queryParam("page", page)
                        .queryParam("pageSize", pageSize)
                        .build())
                .retrieve()
                .onStatus(status -> !status.is2xxSuccessful(), clientResponse ->
                        handleError(clientResponse, path))
                .bodyToMono(MockProductsResponse.class)
                .block();
    }

    public MockProduct getProductById(int productId) {
        final var path = "/api/mock-products/{product_id}";
        return mockApiProductsWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(path)
                        .build(productId))
                .retrieve()
                .onStatus(status -> !status.is2xxSuccessful(), clientResponse ->
                        handleError(clientResponse, path))
                .bodyToMono(MockProduct.class)
                .block();
    }

    private Mono<? extends Throwable> handleError(ClientResponse clientResponse, String path) {
        return clientResponse.bodyToMono(ApiErrorResponse.class)
                .flatMap(errorResponse -> {
                    logger.error("Failed calling mock-api-products API at {} [{}]: {}",
                            path, clientResponse.statusCode().value(), errorResponse.message());
                    return Mono.error(new ApiException(HttpStatus.resolve(clientResponse.statusCode().value()), errorResponse));
                });
    }

}
