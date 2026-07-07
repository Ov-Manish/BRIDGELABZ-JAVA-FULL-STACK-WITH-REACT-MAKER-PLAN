package com.fundoo.apigateway.filter;

import com.fundoo.apigateway.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Date;

@Component
public class JwtAuthFilter implements GlobalFilter, Ordered {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private ReactiveStringRedisTemplate redisTemplate;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // 1. Exclude registration and login endpoints
        if (path.contains("/auth/register") || path.contains("/auth/login")) {
            return chain.filter(exchange);
        }

        // 2. Extract Authorization Header
        String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return onError(exchange, "Missing or Invalid Authorization Header", HttpStatus.UNAUTHORIZED);
        }

        String token = authHeader.substring(7);

        // 3. Handle Logout Request directly at the Gateway level
        if (path.contains("/auth/logout")) {
            try {
                if (!jwtUtil.validateToken(token)) {
                    return onError(exchange, "Invalid or Expired Token", HttpStatus.UNAUTHORIZED);
                }

                Date expiration = jwtUtil.extractExpiration(token);
                long remainingMillis = expiration.getTime() - System.currentTimeMillis();
                long ttlSeconds = remainingMillis > 0 ? (remainingMillis / 1000) : 0;

                String blacklistKey = "blacklist:" + token;

                // Add token to blacklist in Redis, then return 200 OK
                return redisTemplate.opsForValue()
                        .set(blacklistKey, "blacklisted", Duration.ofSeconds(ttlSeconds))
                        .then(Mono.defer(() -> {
                            ServerHttpResponse response = exchange.getResponse();
                            response.setStatusCode(HttpStatus.OK);
                            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
                            String responseBody = "{\"message\":\"Logged out successfully\"}";
                            DataBuffer buffer = response.bufferFactory().wrap(responseBody.getBytes(StandardCharsets.UTF_8));
                            return response.writeWith(Mono.just(buffer));
                        }));
            } catch (Exception e) {
                return onError(exchange, "Logout failed: " + e.getMessage(), HttpStatus.BAD_REQUEST);
            }
        }

        // 4. Validate Token and check Redis Blacklist for other protected endpoints
        try {
            if (!jwtUtil.validateToken(token)) {
                return onError(exchange, "Invalid or Expired Token", HttpStatus.UNAUTHORIZED);
            }

            String blacklistKey = "blacklist:" + token;
            return redisTemplate.hasKey(blacklistKey)
                    .flatMap(isBlacklisted -> {
                        if (Boolean.TRUE.equals(isBlacklisted)) {
                            return onError(exchange, "Token is blacklisted (Logged Out)", HttpStatus.UNAUTHORIZED);
                        }
                        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                                .header(org.springframework.http.HttpHeaders.AUTHORIZATION, authHeader)
                                .build();
                        return chain.filter(exchange.mutate().request(mutatedRequest).build());
                    });
        } catch (Exception e) {
            return onError(exchange, "Authentication failed: " + e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
    }

    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(httpStatus);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        String responseBody = "{\"error\":\"" + err + "\"}";
        DataBuffer buffer = response.bufferFactory().wrap(responseBody.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        return -1; // Run with high priority before other filters
    }
}
