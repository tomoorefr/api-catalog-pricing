package com.github.tomoorefr.api_catalog_pricing.infrastructure.external.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient mockApiProductsWebClient(WebClient.Builder builder, @Value("${app.apis.mock-api-products.url}") String url) {
        return builder
                .baseUrl(url)
                .build();
    }

}
