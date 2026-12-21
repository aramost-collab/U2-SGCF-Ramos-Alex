package com.uteq.sgcf.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Interceptor de Spring MVC: se ejecuta alrededor del controlador.
 * Mide el tiempo de procesamiento de cada solicitud.
 */
@Component
public class TiempoInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(TiempoInterceptor.class);
    private static final String ATRIBUTO_INICIO = "tiempoInicio";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute(ATRIBUTO_INICIO, System.currentTimeMillis());
        return true;   // continuar con el controlador
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        Long inicio = (Long) request.getAttribute(ATRIBUTO_INICIO);
        long duracion = inicio != null ? System.currentTimeMillis() - inicio : -1;
        log.info("[INTERCEPTOR] {} {} -> HTTP {} | Tiempo de procesamiento: {} ms",
                request.getMethod(), request.getRequestURI(), response.getStatus(), duracion);
    }
}
