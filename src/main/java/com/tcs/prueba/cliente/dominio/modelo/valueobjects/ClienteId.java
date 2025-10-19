package com.tcs.prueba.cliente.dominio.modelo.valueobjects;

public record ClienteId(String valor) {
    public ClienteId {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El ID del cliente no puede ser nulo o vacío");
        }
    }

    /**
     * Genera un nuevo ClienteId único utilizando UUID.
     * @return
     */
    public static ClienteId generarId() {
        return new ClienteId(java.util.UUID.randomUUID().toString());
    }
}
