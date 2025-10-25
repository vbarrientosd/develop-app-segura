package com.segura.app.controller;

import com.segura.app.entity.Cliente;
import com.segura.app.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClienteController.class)
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClienteService clienteService;

    @Test
    @WithMockUser
    void testListarClientes() throws Exception {
        Cliente cliente = new Cliente("Juan Pérez", "juan@test.com", "123456789", "Calle Test");
        when(clienteService.findAll()).thenReturn(Arrays.asList(cliente));

        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(view().name("clientes/lista"))
                .andExpect(model().attributeExists("clientes"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testNuevoCliente() throws Exception {
        mockMvc.perform(get("/clientes/nuevo"))
                .andExpect(status().isOk())
                .andExpect(view().name("clientes/form"))
                .andExpect(model().attributeExists("cliente"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testEditarCliente() throws Exception {
        Cliente cliente = new Cliente("Juan Pérez", "juan@test.com", "123456789", "Calle Test");
        cliente.setId(1L);
        when(clienteService.findById(1L)).thenReturn(Optional.of(cliente));

        mockMvc.perform(get("/clientes/editar/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("clientes/form"))
                .andExpect(model().attributeExists("cliente"));
    }

    @Test
    void testAccesoSinAutenticacion() throws Exception {
        mockMvc.perform(get("/clientes"))
                .andExpect(status().is3xxRedirection());
    }
}