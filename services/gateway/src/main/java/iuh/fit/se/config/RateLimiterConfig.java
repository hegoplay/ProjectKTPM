package iuh.fit.se.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import reactor.core.publisher.Mono;

@Configuration
public class RateLimiterConfig {
    
    // Giới hạn rate theo user (dùng cho client-side)
	@Bean("userKeyResolver")
	@Primary
    KeyResolver userKeyResolver() {
        return exchange -> {
            // Lấy userId từ JWT token hoặc header
            String userId = exchange.getRequest().getHeaders().getFirst("Authorization");
            if (userId == null || userId.isEmpty()) {
                userId = "anonymous";
            }
            return Mono.just(userId);
        };
    }
    
    // Giới hạn rate theo IP (dùng cho server-side)
	@Bean("ipKeyResolver")
    KeyResolver ipKeyResolver() {
        return exchange -> {
            String ip = exchange.getRequest().getRemoteAddress().getAddress().getHostAddress();
            return Mono.just(ip);
        };
    }
    
	@Bean(name = "product-rate-limiter-config")
	@Primary
    RedisRateLimiter productRateLimiter() {
        return new RedisRateLimiter(30, 30, 1);
    }

    @Bean(name = "review-rate-limiter-config")
    RedisRateLimiter reviewRateLimiter() {
        return new RedisRateLimiter(30, 30, 1);
    }
    
    @Bean(name = "global-rate-config")
    RedisRateLimiter globalRateLimiter() {
        // 100 requests per 10 seconds
        return new RedisRateLimiter(100, 100, 1);
    }
}