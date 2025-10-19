package com.tcs.prueba.cliente.infraestructura.persistencia.adaptador;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tcs.prueba.cliente.dominio.modelo.Cliente;
import com.tcs.prueba.cliente.dominio.repositorio.ClienteRepositorio;
import com.tcs.prueba.cliente.infraestructura.persistencia.entidad.ClienteEntidad;
import com.tcs.prueba.cliente.infraestructura.persistencia.repositorio.ClienteJPARepositorio;

@Repository
public class ClienteRepositorioAdaptador implements ClienteRepositorio{

    @Autowired
    private ClienteJPARepositorio clienteJPARepositorio;

    @Override
    public Cliente guardar(Cliente cliente) {
        ClienteEntidad entidad = new ClienteEntidad(cliente);
        entidad = clienteJPARepositorio.save(entidad);
        return entidad.toCliente();
    }

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteJPARepositorio.findById(id)
            .map(ClienteEntidad::toCliente);
    }

    @Override
    public Optional<Cliente> buscarPorNumeroIdentificacion(String numeroIdentificacion) {
        return clienteJPARepositorio.findByIdentificacion(numeroIdentificacion)
            .map(ClienteEntidad::toCliente);
    }

    @Override
    public void eliminar(Cliente cliente) {
        clienteJPARepositorio.deleteById(cliente.getId());
    }

    @Override
    public Optional<Cliente> buscarPorClienteId(String clienteId) {
        return clienteJPARepositorio.findByClienteId(clienteId)
            .map(ClienteEntidad::toCliente);
    }

      

    @Override
    public List<Cliente> buscarTodos() {
        return clienteJPARepositorio.findAll()
            .stream()
            .map(ClienteEntidad::toCliente)
            .toList();
    }
}
