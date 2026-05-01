package com.portfolio.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * CORS 跨域資源共享配置
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        
        // 允許的來源（生產環境請指定具體域名）
        config.addAllowedOriginPattern("*");
        
        // 允許的請求方法
        config.addAllowedMethod("GET");
        config.addAllowedMethod("POST");
        config.addAllowedMethod("PUT");
        config.addAllowedMethod("PATCH");
        config.addAllowedMethod("DELETE");
        config.addAllowedMethod("OPTIONS");
        
        // 允許的請求頭
        config.addAllowedHeader("*");
        
        // 允許攜帶憑證
        config.setAllowCredentials(true);
        
        // 預檢請求的有效期（秒）
        config.setMaxAge(3600L);
        
        // 暴露的響應頭
        config.addExposedHeader("Authorization");
        config.addExposedHeader("X-Total-Count");
        config.addExposedHeader("X-Page-Count");
        
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}