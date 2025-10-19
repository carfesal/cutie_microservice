package com.tcs.prueba.cliente.dominio.modelo.valueobjects;

public record Contrasenia(String valor) {
    public Contrasenia {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("La contraseña no puede ser nula o vacía");
        }

        if (valor.length() < 8) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 8 caracteres");
        }

        if (!valor.matches(".*[A-Z].*")) {
            throw new IllegalArgumentException("La contraseña debe contener al menos una letra mayúscula");
        }
    }
}
