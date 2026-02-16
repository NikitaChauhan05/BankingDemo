package com.example.bank.gateway.filter;

import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
@Order(-1)
public class ExceptionHandlingFilter implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {

        return chain.filter(exchange)
                .onErrorResume(ex -> {
                    exchange.getResponse().setStatusCode(
                            HttpStatus.INTERNAL_SERVER_ERROR
                    );
                    return exchange.getResponse().setComplete();
                });
    }
}
