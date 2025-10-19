/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.tcs.prueba.cliente.dominio.modelo;

import java.time.LocalDateTime;

import org.springframework.cglib.core.Local;

import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Correo;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Genero;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Identificacion;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Telefono;

/**
 *
 * @author Usuario
 */
public abstract class Persona {
    private Long id;
    private String nombre;
    private Identificacion identificacion;
    private String direccion;
    private Telefono telefono;
    private Correo correo;
    private Genero genero;
    private LocalDateTime fechaCreacion;
    private Integer edad;

    protected Persona(String nombre, Identificacion identificacion, String direccion, Telefono telefono, Correo correo, Genero genero, Integer edad) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.genero = genero;
        this.edad = edad;
        this.fechaCreacion = LocalDateTime.now();
    }

    protected Persona() {
        this.fechaCreacion = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Identificacion getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(Identificacion identificacion) {
        this.identificacion = identificacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Telefono getTelefono() {
        return telefono;
    }

    public void setTelefono(Telefono telefono) {
        this.telefono = telefono;
    }

    public Correo getCorreo() {
        return correo;
    }

    public void setCorreo(Correo correo) {
        this.correo = correo;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }
}
