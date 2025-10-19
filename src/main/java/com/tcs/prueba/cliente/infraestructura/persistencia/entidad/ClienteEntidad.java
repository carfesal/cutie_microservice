package com.tcs.prueba.cliente.infraestructura.persistencia.entidad;

import java.time.LocalDateTime;

import com.tcs.prueba.cliente.dominio.modelo.Cliente;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Index;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.*;

@Entity
@Table(
    name = "clientes",
    indexes = {
        // Define un índice único en la columna cliente_id
        @Index(name = "idx_cliente_id", columnList = "cliente_id", unique = true),
        @Index(name = "idx_identificacion", columnList = "identificacion", unique = true),
        @Index(name = "idx_correo", columnList = "correo", unique = true)
    }

)
public class ClienteEntidad {
    // Atributos de la entidad
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "identificacion", nullable = false, unique = true)
    private String identificacion;

    @Column(name = "direccion", nullable = false)
    private String direccion;

    @Column(name = "telefono", nullable = false)
    private String telefono;

    @Column(name = "correo", nullable = false, unique = true)
    private String correo;

    @Column(name = "genero", nullable = false)
    private String genero;

    @Column(name = "edad", nullable = false)
    private Integer edad;

    @Column(name = "estado", nullable = false)
    private String estado;

    @Column(name = "cliente_id", nullable = false, unique = true)
    private String clienteId;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "contrasena", nullable = false, length = 100)
    private String contrasena;

    public ClienteEntidad() {}

    public ClienteEntidad(Cliente cliente) {
        this.id = cliente.getId();
        this.nombre = cliente.getNombre();
        this.identificacion = cliente.getIdentificacion().valor();
        this.direccion = cliente.getDireccion();
        this.telefono = cliente.getTelefono().valor();
        this.correo = cliente.getCorreo().valor();
        this.genero = cliente.getGenero().valor();
        this.edad = cliente.getEdad();
        this.estado = cliente.getEstado().name();
        this.clienteId = cliente.getClienteId().valor();
        this.fechaCreacion = cliente.getFechaCreacion();
    }

    public static ClienteEntidad fromCliente(Cliente cliente) {
        return new ClienteEntidad(cliente);
    }

    public Cliente toCliente() {
        Cliente cliente = new Cliente(
            this.nombre,
            new Identificacion(this.identificacion),
            this.direccion,
            new Telefono(this.telefono),
            new Correo(this.correo),
            new Genero(this.genero),
            this.edad,
            new ClienteId(this.clienteId),
            new Contrasenia(this.contrasena)
        );

        cliente.setId(this.id);
        cliente.setFechaCreacion(this.fechaCreacion);
        cliente.setEstado(EstadoCliente.valueOf(this.estado));
        // Aquí puedes mapear otros campos si es necesario
        return cliente;
    }

    // Getters y Setters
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

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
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

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
