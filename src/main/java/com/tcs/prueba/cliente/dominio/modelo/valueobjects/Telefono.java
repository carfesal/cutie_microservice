package com.tcs.prueba.cliente.dominio.modelo.valueobjects;

public record Telefono(String valor) {
    public Telefono {
        if (valor == null || !valor.matches("\\d{10}")) {
            throw new IllegalArgumentException("El teléfono debe contener exactamente 10 dígitos.");
        }
    }

    @Override
    public String toString() {
        return valor;
    }
}
