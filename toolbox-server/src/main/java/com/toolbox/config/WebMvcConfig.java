package com.toolbox.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC 配置，主要为前端开发环境提供跨域支持。
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 允许 /api/** 路径的跨域请求。
     * 开发阶段 Vite dev server 端口与后端不同，需要放开 CORS。
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOriginPatterns("*")
                .allowedMethods("*")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}
