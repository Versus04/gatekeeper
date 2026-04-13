package com.example.gatekeeper.interceptor;

import com.example.gatekeeper.service.ApiKeyService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class RequestInterceptorConfig implements WebMvcConfigurer {
    private final ApiKeyService apiKeyService;
    public RequestInterceptorConfig(ApiKeyService apiKeyService){
        this.apiKeyService = apiKeyService;
    }
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new RequestInterceptor(apiKeyService));
    }
}
