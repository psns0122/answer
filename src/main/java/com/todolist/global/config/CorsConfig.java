package com.todolist.global.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {
  
  @Value("${app.cors.enabled:true}")
  private boolean corsEnabled;
  
  @Value("${app.cors.allowed-origins:http://localhost:5173,http://localhost:5174}")
  private String allowedOriginsCsv;
  
  @Bean
  public CorsConfigurationSource corsConfigurationSource() {
    if (!corsEnabled) return request -> null;
    
    CorsConfiguration conf = new CorsConfiguration();
    conf.setAllowCredentials(true);
    
    if (StringUtils.hasText(allowedOriginsCsv)) {
      String[] origins = allowedOriginsCsv.split(",");
      for (String o : origins) {
        conf.addAllowedOriginPattern(o.trim());
      }
    }
    
    conf.setAllowedMethods(List.of("GET","POST","PUT","PATCH","DELETE","OPTIONS"));
    conf.setAllowedHeaders(List.of("Authorization","Content-Type","X-Requested-With","Accept","Origin"));
    conf.setExposedHeaders(List.of("X-Token-Expired", "WWW-Authenticate"));
    conf.setMaxAge(3600L);
    
    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", conf);
    return source;
  }
}