package com.tcs.prueba.cliente.dominio.modelo.valueobjects;

public record Identificacion(String valor) {
    public Identificacion {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("La identificación no puede ser nula o vacía");
        }
        if (!valor.matches("\\d{10}")) {
            throw new IllegalArgumentException("La identificación debe tener 10 dígitos numéricos");
        }
    }

    @Override
    public String toString() {
        return valor;
    }
}
