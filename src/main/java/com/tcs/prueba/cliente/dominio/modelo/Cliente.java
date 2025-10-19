/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.tcs.prueba.cliente.dominio.modelo;

import com.tcs.prueba.cliente.dominio.modelo.valueobjects.ClienteId;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Contrasenia;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Correo;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.EstadoCliente;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Genero;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Identificacion;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Telefono;

/**
 *
 * @author Usuario
 */
public class Cliente extends Persona {
    private ClienteId clienteId;
    private EstadoCliente estado;
    private Contrasenia contrasenia;

    public Cliente(ClienteId clienteId, EstadoCliente estado, Contrasenia contrasenia) {
        this.clienteId = clienteId;
        this.estado = estado;
        this.contrasenia = contrasenia;
    }

    public Cliente() {
        super();
        this.estado = EstadoCliente.ACTIVO;
        this.clienteId = ClienteId.generarId();
    }

    public Cliente(String nombre, Identificacion identificacion, String direccion, Telefono telefono, Correo correo, Genero genero, Integer edad, ClienteId clienteId, Contrasenia contrasenia) {
        super(nombre, identificacion, direccion, telefono, correo, genero, edad);
        this.clienteId = clienteId;
        this.estado = EstadoCliente.ACTIVO;
        this.contrasenia = contrasenia;
    }

    public void setEstado(EstadoCliente estado) {
        this.estado = estado;
    }

    public ClienteId getClienteId() {
        return clienteId;
    }

    public EstadoCliente getEstado() {
        return estado;
    }

    public Contrasenia getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(Contrasenia contrasenia) {
        this.contrasenia = contrasenia;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "clienteId=" + clienteId +
                ", estado=" + estado +
                ", contrasenia=" + contrasenia +    
                '}';
    
    }

    
}    
