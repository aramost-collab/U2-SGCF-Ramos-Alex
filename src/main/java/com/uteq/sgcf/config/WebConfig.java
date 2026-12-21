package com.uteq.sgcf.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final TiempoInterceptor tiempoInterceptor;

    public WebConfig(TiempoInterceptor tiempoInterceptor) {
        this.tiempoInterceptor = tiempoInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tiempoInterceptor).addPathPatterns("/api/**", "/marcas");
    }
}
