package com.tcs.prueba.cliente.dominio.modelo.valueobjects;

public record Genero(String valor) {
    public Genero {
        if (valor == null || !(valor.equalsIgnoreCase("M") || valor.equalsIgnoreCase("F"))) {
            throw new IllegalArgumentException("Género inválido. Debe ser 'M' o 'F'");
        }
    }

    @Override
    public String toString() {
        return valor;
    }
}
