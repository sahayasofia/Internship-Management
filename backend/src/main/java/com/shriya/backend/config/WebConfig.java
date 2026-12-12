package com.shriya.backend.config;

import com.shriya.backend.security.OwnershipInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final OwnershipInterceptor ownershipInterceptor;

    @Override
    public void addResourceHandlers(
            ResourceHandlerRegistry registry
    ) {

        // Legacy local resume files (new resumes are stored on Cloudinary)
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");

    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        // Students may only use their own {userId} in API paths
        registry.addInterceptor(ownershipInterceptor)
                .addPathPatterns("/api/**");

    }

}
