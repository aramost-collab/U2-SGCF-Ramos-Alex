package com.uteq.sgcf.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro de Servlet: se ejecuta ANTES de que la petición llegue a Spring MVC.
 * Registra el método HTTP y la URL de cada solicitud.
 */
@Component
public class AuditoriaFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(AuditoriaFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String query = request.getQueryString();
        String url = request.getRequestURL() + (query != null ? "?" + query : "");
        log.info("[FILTRO] Método: {} | URL: {}", request.getMethod(), url);
        filterChain.doFilter(request, response);
    }
}
