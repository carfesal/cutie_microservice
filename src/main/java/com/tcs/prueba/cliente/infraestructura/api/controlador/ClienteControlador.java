package com.tcs.prueba.cliente.infraestructura.api.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.prueba.cliente.aplicacion.dto.ClienteDTO;
import com.tcs.prueba.cliente.aplicacion.dto.ClienteRequestDTO;
import com.tcs.prueba.cliente.aplicacion.puerto.ClientePuerto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteControlador {
    
    @Autowired
    private ClientePuerto clienteServicio;

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> buscarTodos() {
        return ResponseEntity.ok(clienteServicio.obtenerTodosLosClientes());
    }

    @GetMapping("/{clienteId}")
    public ResponseEntity<ClienteDTO> buscarPorId(@PathVariable String clienteId) {
        return ResponseEntity.ok(clienteServicio.obtenerClientePorId(clienteId));
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> crearCliente(@Valid @RequestBody ClienteRequestDTO clienteDTO) {
        ClienteDTO nuevoCliente = clienteServicio.crearCliente(convertirAClienteDTO(clienteDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
    }

    @PutMapping("/{clienteId}")
    public ResponseEntity<ClienteDTO> actualizarCliente(@PathVariable String clienteId, @Valid
            @RequestBody ClienteRequestDTO clienteDTO) {
        ClienteDTO clienteActualizado = clienteServicio.actualizarCliente(clienteId, convertirAClienteDTO(clienteDTO));
        return ResponseEntity.ok(clienteActualizado);
    }

    @DeleteMapping("/{clienteId}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable String clienteId) {
        clienteServicio.eliminarCliente(clienteId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Convierte un ClienteRequestDTO a ClienteDTO
     * @param request
     * @return
     */
    private ClienteDTO convertirAClienteDTO(ClienteRequestDTO request) {
        ClienteDTO dto = new ClienteDTO();
        dto.setNombre(request.getNombre());
        dto.setGenero(request.getGenero());
        dto.setEdad(request.getEdad());
        dto.setIdentificacion(request.getIdentificacion());
        dto.setDireccion(request.getDireccion());
        dto.setTelefono(request.getTelefono());
        dto.setContrasenia(request.getContrasena());
        return dto;
    }
}