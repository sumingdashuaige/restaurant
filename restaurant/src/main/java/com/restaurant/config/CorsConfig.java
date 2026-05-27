package com.restaurant.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 跨域配置
 * 允许前端（http://localhost:5173）访问后端API
 * 

 * 注意：
 * - 如果已经在各个Controller上使用了 @CrossOrigin 注解，可以不使用此配置
 * - 推荐使用此全局配置，统一管理跨域设置
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")  // 允许所有路径
                .allowedOrigins(
                    "http://localhost:5173"      // 开发环境前端地址

                )
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")  // 允许的HTTP方法
                .allowedHeaders("*")              // 允许所有请求头
                .allowCredentials(true)           // 允许携带凭证（如Cookie）
                .maxAge(3600);                    // 预检请求的缓存时间（秒）
    }
}

