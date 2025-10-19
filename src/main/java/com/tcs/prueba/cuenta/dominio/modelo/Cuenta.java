/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.tcs.prueba.cuenta.dominio.modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.tcs.prueba.cuenta.dominio.modelo.valueobjects.EstadoCuenta;
import com.tcs.prueba.cuenta.dominio.modelo.valueobjects.NumeroCuenta;
import com.tcs.prueba.cuenta.dominio.modelo.valueobjects.Saldo;
import com.tcs.prueba.cuenta.dominio.modelo.valueobjects.TipoCuenta;

/**
 *
 * @author Usuario
 */
public class Cuenta {
    private Long id;
    private NumeroCuenta numeroCuenta;
    private TipoCuenta tipoCuenta;
    private Saldo saldo;
    private EstadoCuenta estado;
    private String clienteId;
    private LocalDateTime fechaCreacion;

    public Cuenta(NumeroCuenta numeroCuenta, TipoCuenta tipoCuenta, Saldo saldo, EstadoCuenta estado, String clienteId) {
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.saldo = saldo;
        this.estado = estado;
        this.clienteId = clienteId;
        this.fechaCreacion = LocalDateTime.now();
    }

    /**
     * Constructor por defecto que genera un número de cuenta aleatorio,
     * establece el saldo inicial en 0.0 y la cuenta en estado activa.
     */
    public Cuenta() {
        this.numeroCuenta = NumeroCuenta.generNumeroCuenta();
        this.saldo = new Saldo(BigDecimal.valueOf(0.0));
        this.estado = EstadoCuenta.ACTIVA;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public NumeroCuenta getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(NumeroCuenta numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public TipoCuenta getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(TipoCuenta tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public Saldo getSaldo() {
        return saldo;
    }

    public void setSaldo(Saldo saldo) {
        this.saldo = saldo;
    }

    public EstadoCuenta getEstado() {
        return estado;
    }

    public void setEstado(EstadoCuenta estado) {
        this.estado = estado;
    }

    public String getClienteId() {
        return clienteId;
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
