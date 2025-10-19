package com.tcs.prueba.cliente.aplicacion.puerto;

import java.util.List;

import com.tcs.prueba.cliente.aplicacion.dto.ClienteDTO;

public interface ClientePuerto {
    ClienteDTO crearCliente(ClienteDTO clienteDTO);
    ClienteDTO obtenerClientePorId(String clienteId);
    void eliminarCliente(String clienteId);
    ClienteDTO actualizarCliente(String clienteId, ClienteDTO clienteDTO);
    List<ClienteDTO> obtenerTodosLosClientes();
    
}
