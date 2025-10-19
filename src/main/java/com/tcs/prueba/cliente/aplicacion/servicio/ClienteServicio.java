package com.tcs.prueba.cliente.aplicacion.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tcs.prueba.cliente.aplicacion.dto.ClienteDTO;
import com.tcs.prueba.cliente.aplicacion.puerto.ClientePuerto;
import com.tcs.prueba.cliente.dominio.modelo.Cliente;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.ClienteId;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Contrasenia;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Correo;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Genero;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Identificacion;
import com.tcs.prueba.cliente.dominio.modelo.valueobjects.Telefono;
import com.tcs.prueba.cliente.dominio.repositorio.ClienteRepositorio;
import com.tcs.prueba.cliente.infraestructura.persistencia.repositorio.ClienteJPARepositorio;

@Service
@Transactional
public class ClienteServicio implements ClientePuerto {

    private final ClienteRepositorio clienteRepositorio;

    @Autowired
    public ClienteServicio(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }

    @Override
    public ClienteDTO crearCliente(ClienteDTO clienteDTO) {
        Identificacion identificacion = new Identificacion(clienteDTO.getIdentificacion());

        if (clienteRepositorio.buscarPorNumeroIdentificacion(identificacion.valor()).isPresent()) {
            throw new IllegalArgumentException("La identificación ya está en uso.");
        }

        Cliente cliente = new Cliente(
            clienteDTO.getNombre(),
            identificacion,
            clienteDTO.getDireccion(),
            new Telefono(clienteDTO.getTelefono()),
            new Correo(clienteDTO.getCorreo()),
            new Genero(clienteDTO.getGenero()),
            clienteDTO.getEdad(),
            new ClienteId(clienteDTO.getClienteId()),
            new Contrasenia(clienteDTO.getContrasenia())
        );

        Cliente clienteGuardado = clienteRepositorio.guardar(cliente);

        return convertirADTO(clienteGuardado);
    }

    @Override
    public ClienteDTO obtenerClientePorId(String clienteId) {
        ClienteId id = new ClienteId(clienteId);
        return clienteRepositorio.buscarPorClienteId(id.valor())
                .map(this::convertirADTO)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado con ID: " + clienteId));
    }

    @Override
    public void eliminarCliente(String clienteId) {
        ClienteId id = new ClienteId(clienteId);

        Cliente cliente = clienteRepositorio.buscarPorClienteId(id.valor())
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado con ID: " + clienteId));

        clienteRepositorio.eliminar(cliente);

        // Si hay lógica adicional para eliminar cuentas asociadas, se implementaría aquí.        
    }

    @Override
    public ClienteDTO actualizarCliente(String clienteId, ClienteDTO clienteDTO) {
        ClienteId id = new ClienteId(clienteId);

        Cliente clienteExistente = clienteRepositorio.buscarPorClienteId(id.valor())
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado con ID: " + clienteId));

        // Actualizar los campos del cliente existente
        clienteExistente.setNombre(clienteDTO.getNombre());
        clienteExistente.setDireccion(clienteDTO.getDireccion());
        clienteExistente.setTelefono(new Telefono(clienteDTO.getTelefono()));
        clienteExistente.setCorreo(new Correo(clienteDTO.getCorreo()));
        clienteExistente.setGenero(new Genero(clienteDTO.getGenero()));
        clienteExistente.setEdad(clienteDTO.getEdad());

        if (clienteDTO.getContrasenia() != null && !clienteDTO.getContrasenia().isEmpty()) {
            clienteExistente.setContrasenia(new Contrasenia(clienteDTO.getContrasenia()));
        }

        Cliente clienteActualizado = clienteRepositorio.guardar(clienteExistente);

        return convertirADTO(clienteActualizado);
    }

    @Override
    public List<ClienteDTO> obtenerTodosLosClientes() {
        List<Cliente> clientes = clienteRepositorio.buscarTodos();

        return clientes.stream()
                .map(this::convertirADTO)
                .toList();
    }

    /**
     * Convierte una entidad Cliente a un DTO ClienteDTO.
     * @param cliente
     * @return
     */
    private ClienteDTO convertirADTO(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setIdentificacion(cliente.getIdentificacion().valor());
        dto.setDireccion(cliente.getDireccion());
        dto.setTelefono(cliente.getTelefono().valor());
        dto.setCorreo(cliente.getCorreo().valor());
        dto.setGenero(cliente.getGenero().valor());
        dto.setEdad(cliente.getEdad());
        dto.setEstado(cliente.getEstado().name());
        dto.setClienteId(cliente.getClienteId().valor());
        dto.setFechaCreacion(cliente.getFechaCreacion());
        // No incluir la contraseña en el DTO por razones de seguridad
        return dto;
    }
}
