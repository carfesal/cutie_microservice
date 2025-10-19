package com.tcs.prueba.cuenta.dominio.modelo.valueobjects;

import java.math.BigDecimal;

public record Saldo(BigDecimal valor) {
    public Saldo {
        if (valor == null) {
            throw new IllegalArgumentException("El saldo no puede ser nulo");
        }
    }

    /**
     * 
     * @param otro
     * @return
     */
    public Saldo agregar(Saldo otro) {
        return new Saldo(this.valor.add(otro.valor));
    }

    /**
     * 
     * @param otro
     * @return
     */
    public Saldo restar(Saldo otro) {
        BigDecimal nuevoValor = this.valor.subtract(otro.valor);
        if (nuevoValor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("No le queda dinero");
        }
        return new Saldo(nuevoValor);
    }

    @Override
    public String toString() {
        return valor.toString();
    }
}