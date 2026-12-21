package com.uteq.sgcf.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * DTO de entrada: datos que el cliente envía para registrar o actualizar una marca.
 * El id NO se recibe: se genera automáticamente en el servicio.
 */
public record MarcaRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre no puede superar los 80 caracteres")
        String nombre,

        @NotBlank(message = "El país de origen es obligatorio")
        String paisOrigen,

        @Size(max = 300, message = "La descripción no puede superar los 300 caracteres")
        String descripcion,

        @NotBlank(message = "La categoría es obligatoria")
        String categoria,

        @Pattern(regexp = "^https?://.+", message = "El sitio web debe iniciar con http:// o https://")
        String sitioWeb,

        @PastOrPresent(message = "La fecha de registro no puede ser futura")
        LocalDate fechaRegistro,

        Boolean activa
) {
}
