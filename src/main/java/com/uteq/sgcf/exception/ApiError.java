package com.uteq.sgcf.exception;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Estructura JSON estándar para todos los errores de la API.
 */
public record ApiError(
        LocalDateTime timestamp,
        int status,
        String error,
        String mensaje,
        String ruta,
        List<String> detalles
) {
}
