package com.valledelsol.emergencias.model;

public class Emergencia {

    private Long id;
    private String tipo;
    private String descripcion;
    private String ubicacion;

    public Emergencia() {}

    public Emergencia(Long id, String tipo, String descripcion, String ubicacion) {
        this.id = id;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.ubicacion = ubicacion;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
}