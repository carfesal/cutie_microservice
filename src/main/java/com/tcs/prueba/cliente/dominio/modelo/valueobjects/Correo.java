package com.tcs.prueba.cliente.dominio.modelo.valueobjects;

public record Correo(String valor) {
    public Correo {
        if (valor == null || !valor.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Correo electrónico inválido");
        }
    }

    @Override
    public String toString() {
        return valor;
    }
}
