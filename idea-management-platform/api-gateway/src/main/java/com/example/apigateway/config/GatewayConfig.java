package com.example.apigateway.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import com.example.apigateway.filter.JwtAuthenticationFilter;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Autowired
    private JwtAuthenticationFilter filter;

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r.path("/auth/**")
                        .uri("lb://auth-service"))
                .route("idea-service", r -> r.path("/ideas/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://idea-service"))
                .route("approval-service", r -> r.path("/approvals/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://approval-service"))
                .route("vote-comment-service", r -> r.path("/votes/**", "/comments/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://vote-comment-service"))
                .route("analytics-service", r -> r.path("/analytics/**")
                        .filters(f -> f.filter(filter))
                        .uri("lb://analytics-service"))
                .build();
    }

}
