package com.tcs.prueba.cliente.dominio.modelo.valueobjects;

public enum EstadoCliente {
    ACTIVO("Activo"),
    INACTIVO("Inactivo");

    private String nombre;

    EstadoCliente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
