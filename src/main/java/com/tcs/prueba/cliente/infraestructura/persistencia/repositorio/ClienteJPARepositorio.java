package com.tcs.prueba.cliente.infraestructura.persistencia.repositorio;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.prueba.cliente.infraestructura.persistencia.entidad.ClienteEntidad;

public interface ClienteJPARepositorio extends JpaRepository<ClienteEntidad, Long> {
    Optional<ClienteEntidad> findByClienteId(String clienteId);
    Optional<ClienteEntidad> findByIdentificacion(String identificacion);
    boolean existsByIdentificacion(String identificacion);    
}
