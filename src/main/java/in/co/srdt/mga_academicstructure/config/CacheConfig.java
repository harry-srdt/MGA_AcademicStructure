package in.co.srdt.mga_academicstructure.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CacheConfig {

    @Bean
    public CacheManager caffeineCacheManager() {
        return new CaffeineCacheManager();
    }
}