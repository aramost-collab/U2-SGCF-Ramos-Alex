package com.uteq.sgcf.dto;

import java.time.LocalDate;

/**
 * DTO de salida: datos que la API devuelve al cliente.
 */
public record MarcaResponse(
        Long id,
        String nombre,
        String paisOrigen,
        String descripcion,
        LocalDate fechaRegistro,
        Boolean activa,
        String sitioWeb,
        String categoria
) {
}
