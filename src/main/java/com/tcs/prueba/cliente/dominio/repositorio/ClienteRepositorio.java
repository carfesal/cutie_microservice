package com.tcs.prueba.cliente.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.tcs.prueba.cliente.dominio.modelo.Cliente;

public interface ClienteRepositorio {
    Cliente guardar(Cliente cliente);
    Optional<Cliente> buscarPorId(Long id);
    Optional<Cliente> buscarPorNumeroIdentificacion(String numeroIdentificacion);
    void eliminar(Cliente cliente);
    Optional<Cliente> buscarPorClienteId(String clienteId);
    List<Cliente> buscarTodos();
}
