package com.segura.app.controller;

import com.segura.app.entity.Cliente;
import com.segura.app.service.ClienteService;
import javax.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteService.findAll());
        return "clientes/lista";
    }

    @GetMapping("/nuevo")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/form";
    }

    @PostMapping("/guardar")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public String guardar(@Valid @ModelAttribute Cliente cliente, 
                         BindingResult result, 
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "clientes/form";
        }

        if (cliente.getId() == null && clienteService.existsByEmail(cliente.getEmail())) {
            result.rejectValue("email", "error.cliente", "Ya existe un cliente con este email");
            return "clientes/form";
        }

        if (cliente.getId() != null && clienteService.existsByEmailAndIdNot(cliente.getEmail(), cliente.getId())) {
            result.rejectValue("email", "error.cliente", "Ya existe un cliente con este email");
            return "clientes/form";
        }

        clienteService.save(cliente);
        redirectAttributes.addFlashAttribute("success", "Cliente guardado correctamente");
        return "redirect:/clientes";
    }

    @GetMapping("/editar/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return clienteService.findById(id)
                .map(cliente -> {
                    model.addAttribute("cliente", cliente);
                    return "clientes/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Cliente no encontrado");
                    return "redirect:/clientes";
                });
    }

    @PostMapping("/eliminar/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            clienteService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Cliente eliminado correctamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar cliente");
        }
        return "redirect:/clientes";
    }
}