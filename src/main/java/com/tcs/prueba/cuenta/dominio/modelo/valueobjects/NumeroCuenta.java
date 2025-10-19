package com.tcs.prueba.cuenta.dominio.modelo.valueobjects;

public record NumeroCuenta(String valor) {

    public NumeroCuenta {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El número de cuenta no puede ser nulo o vacío");
        }
        if (!valor.matches("\\d{10}")) {
            throw new IllegalArgumentException("El número de cuenta debe tener 10 dígitos");
        }        
    }

    @Override
    public String toString() {
        return valor;
    }

    /**
     * 
     * @return
     */
    public static NumeroCuenta generNumeroCuenta() {
        StringBuilder numero = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            int digito = (int) (Math.random() * 10);
            numero.append(digito);
        }
        return new NumeroCuenta(numero.toString());
    }   
}