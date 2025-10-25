package com.segura.app.service;

import com.segura.app.entity.Cliente;
import com.segura.app.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    private Cliente cliente;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("Juan Pérez", "juan@test.com", "123456789", "Calle Test 123");
        cliente.setId(1L);
    }

    @Test
    void testFindAll() {
        List<Cliente> clientes = Arrays.asList(cliente);
        when(clienteRepository.findAll()).thenReturn(clientes);

        List<Cliente> result = clienteService.findAll();

        assertEquals(1, result.size());
        assertEquals("Juan Pérez", result.get(0).getNombre());
    }

    @Test
    void testFindById() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Optional<Cliente> result = clienteService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Juan Pérez", result.get().getNombre());
    }

    @Test
    void testSave() {
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);

        Cliente result = clienteService.save(cliente);

        assertNotNull(result);
        assertEquals("Juan Pérez", result.getNombre());
        verify(clienteRepository).save(any(Cliente.class));
    }

    @Test
    void testSanitizeInput() {
        Cliente clienteConScript = new Cliente("<script>alert('xss')</script>", "test@test.com", "123456789", null);
        when(clienteRepository.save(any(Cliente.class))).thenReturn(clienteConScript);

        Cliente result = clienteService.save(clienteConScript);

        assertFalse(result.getNombre().contains("<script>"));
        assertTrue(result.getNombre().contains("&lt;script&gt;"));
    }
}