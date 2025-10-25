package com.segura.app.service;

import com.segura.app.entity.Cliente;
import com.segura.app.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente save(Cliente cliente) {
        // Sanitizar datos de entrada
        cliente.setNombre(sanitizeInput(cliente.getNombre()));
        cliente.setEmail(sanitizeInput(cliente.getEmail()));
        cliente.setTelefono(sanitizeInput(cliente.getTelefono()));
        if (cliente.getDireccion() != null) {
            cliente.setDireccion(sanitizeInput(cliente.getDireccion()));
        }
        return clienteRepository.save(cliente);
    }

    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }

    public List<Cliente> findByNombre(String nombre) {
        return clienteRepository.findByNombreContainingIgnoreCase(sanitizeInput(nombre));
    }

    public boolean existsByEmail(String email) {
        return clienteRepository.findByEmail(email).isPresent();
    }

    public boolean existsByEmailAndIdNot(String email, Long id) {
        return clienteRepository.existsByEmailAndIdNot(email, id);
    }

    private String sanitizeInput(String input) {
        if (input == null) return null;
        return input.trim()
                .replaceAll("<", "&lt;")
                .replaceAll(">", "&gt;")
                .replaceAll("\"", "&quot;")
                .replaceAll("'", "&#x27;")
                .replaceAll("/", "&#x2F;");
    }
}