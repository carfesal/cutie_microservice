package com.tcs.prueba.cuenta.dominio.modelo.valueobjects;

public enum EstadoCuenta {
    ACTIVA("Activa"),
    INACTIVA("Inactiva"),
    SUSPENDIDA("Suspendida");

    private String descripcion;

    EstadoCuenta(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
