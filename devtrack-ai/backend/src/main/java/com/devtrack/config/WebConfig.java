package com.devtrack.config;
import org.springframework.context.annotation.*;import org.springframework.web.servlet.config.annotation.*;import org.springframework.web.client.RestTemplate;
@Configuration public class WebConfig implements WebMvcConfigurer {@Bean public RestTemplate restTemplate(){return new RestTemplate();} @Override public void addCorsMappings(CorsRegistry r){r.addMapping("/api/**").allowedOrigins("http://localhost:8080").allowedMethods("GET","POST","PUT","DELETE","OPTIONS").allowCredentials(true);}}
