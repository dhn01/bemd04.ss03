package com.example.apigateway.filters;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class LoggingFilter implements GatewayFilter, Ordered {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("Incoming request to: {}", exchange.getRequest().getURI().getPath());
        long startTime = System.currentTimeMillis();
        ServerHttpRequest request = exchange.getRequest();
        ServerHttpResponse response = exchange.getResponse();

        response.getHeaders().add(
                "X-System-Name",
                "Api-Gateway-System"
        );

        return chain.filter(exchange)
                .doOnError(throwable -> {
                    long duration = System.currentTimeMillis() - startTime;
                    log.error("!!! [ERROR-FILTER] Request failed: {}, {} | Error: {} | Time: {} ms",
                            request.getMethod(),
                            request.getURI(),
                            throwable.getMessage(),
                            duration);
                })
                .doFinally(signalType -> {
                    long duration = System.currentTimeMillis() - startTime;
                    ServerHttpResponse response = exchange.getResponse();

                    log.info("<<< [POST-FILTER] Outgoing Resposne: {} {} | Status: {} | Time: {} ms",
                            request.getMethod(),
                            request.getURI(),
                            response.getStatusCode(),
                            duration);

                });
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
