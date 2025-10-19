/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.tcs.prueba.cuenta.dominio.modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.tcs.prueba.cuenta.dominio.modelo.valueobjects.NumeroCuenta;
import com.tcs.prueba.cuenta.dominio.modelo.valueobjects.Saldo;
import com.tcs.prueba.cuenta.dominio.modelo.valueobjects.TipoMovimiento;


public class Movimiento {
    private Long id;
    private TipoMovimiento tipoMovimiento;
    private BigDecimal valor; 
    private Saldo saldo;
    private NumeroCuenta numeroCuenta;
    private LocalDateTime fecha;

    /**
     * 
     * @param tipoMovimiento
     * @param valor
     * @param saldo
     * @param numeroCuenta
     */
    public Movimiento(TipoMovimiento tipoMovimiento, BigDecimal valor, Saldo saldo, NumeroCuenta numeroCuenta) {
        this.tipoMovimiento = tipoMovimiento;
        this.valor = valor;
        this.saldo = saldo;
        this.numeroCuenta = numeroCuenta;
        this.fecha = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoMovimiento getTipoMovimiento() {
        return tipoMovimiento;
    }

    public void setTipoMovimiento(TipoMovimiento tipoMovimiento) {
        this.tipoMovimiento = tipoMovimiento;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Saldo getSaldo() {
        return saldo;
    }

    public void setSaldo(Saldo saldo) {
        this.saldo = saldo;
    }

    public NumeroCuenta getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(NumeroCuenta numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
}
