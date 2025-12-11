package com.gateway.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AppConfig {

//    this configuration for make single entry point in microservices(API Gateway)
    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(r -> r.path("/user/**")
                        .filters(f -> f.rewritePath("/user/(?<segment>.*)", "/${segment}")
                                .addResponseHeader("X-Custom-header", "this is created by amit"))
                        .uri("lb://user-service"))
                
                .route(r -> r.path("/hotel/**")
                        .filters(f -> f.rewritePath("/hotel/(?<segment>.*)", "/${segment}"))
                        .uri("lb://hotel-service"))
                
                .route(r -> r.path("/rating/**")
                        .filters(f -> f.rewritePath("/rating/(?<segment>.*)", "/${segment}"))
                        .uri("lb://rating-service"))
                .build();
    }
    
    @Bean
    public WebClient userServiceWebClient(WebClient.Builder builder){
        return builder
                .baseUrl("lb://USER-SERVICE")
                .build();
    }
    @Bean
    @LoadBalanced
    public WebClient.Builder builder(){
        return WebClient.builder();
    }
}
