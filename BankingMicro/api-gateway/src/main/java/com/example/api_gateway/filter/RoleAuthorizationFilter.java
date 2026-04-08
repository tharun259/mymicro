package com.example.api_gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class RoleAuthorizationFilter implements GlobalFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();
        HttpMethod method = request.getMethod();
        String role = request.getHeaders().getFirst("X-ROLE");

        if (path.startsWith("/auth/")) {
            return chain.filter(exchange);
        }

        if (role == null) {
            return deny(exchange, HttpStatus.UNAUTHORIZED);
        }

        /* ===================== ADMIN ONLY ===================== */

        if (
                path.equals("/users") && method == HttpMethod.GET ||
                        path.matches("/users/.*/block") && method == HttpMethod.PUT ||

                        path.equals("/account-requests") && method == HttpMethod.GET ||
                        path.startsWith("/account-requests/approve") ||
                        path.startsWith("/account-requests/reject") ||

                        path.equals("/accounts") && method == HttpMethod.GET ||
                        isAccountBlock(path, method) ||

                        path.equals("/transactions/all")
        ) {
            if (!role.equals("ADMIN")) {
                return deny(exchange, HttpStatus.FORBIDDEN);
            }
        }

        /* ===================== USER ONLY ===================== */

        if (
                path.equals("/users") && method == HttpMethod.POST ||

                        path.matches("/users/\\d+") && method == HttpMethod.GET ||
                        path.matches("/users/\\d+") && method == HttpMethod.PUT ||

                        path.startsWith("/account-requests/apply") && method == HttpMethod.POST ||
                        path.startsWith("/account-requests/user") && method == HttpMethod.GET ||

                        path.startsWith("/accounts/user") && method == HttpMethod.GET ||

                        path.startsWith("/transactions") && method == HttpMethod.POST ||
                        path.matches("/transactions/\\d+") && method == HttpMethod.GET
        ) {
            if (!role.equals("USER")) {
                return deny(exchange, HttpStatus.FORBIDDEN);
            }
        }

        /* ===================== INTERNAL ONLY ===================== */

        if (path.matches("/accounts/\\d+/(credit|debit)")) {
            if (!role.equals("ADMIN")) { // later INTERNAL
                return deny(exchange, HttpStatus.FORBIDDEN);
            }
        }

        return chain.filter(exchange);
    }

    private Mono<Void> deny(ServerWebExchange exchange, HttpStatus status) {
        exchange.getResponse().setStatusCode(status);
        return exchange.getResponse().setComplete();
    }

    private boolean isAccountBlock(String path, HttpMethod method) {
        return path.matches("/accounts/\\d+") && method == HttpMethod.PUT;
    }
}