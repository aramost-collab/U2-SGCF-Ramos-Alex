package com.uteq.sgcf.model;

import java.time.LocalDate;

/**
 * Entidad de dominio: Marca de producto.
 */
public class Marca {

    private Long id;
    private String nombre;
    private String paisOrigen;
    private String descripcion;
    private LocalDate fechaRegistro;
    private Boolean activa;
    private String sitioWeb;
    private String categoria;

    public Marca() {
    }

    public Marca(Long id, String nombre, String paisOrigen, String descripcion,
                 LocalDate fechaRegistro, Boolean activa, String sitioWeb, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.paisOrigen = paisOrigen;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.activa = activa;
        this.sitioWeb = sitioWeb;
        this.categoria = categoria;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPaisOrigen() { return paisOrigen; }
    public void setPaisOrigen(String paisOrigen) { this.paisOrigen = paisOrigen; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public Boolean getActiva() { return activa; }
    public void setActiva(Boolean activa) { this.activa = activa; }

    public String getSitioWeb() { return sitioWeb; }
    public void setSitioWeb(String sitioWeb) { this.sitioWeb = sitioWeb; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}
