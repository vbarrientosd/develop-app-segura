package com.segura.app.config;

import com.segura.app.entity.User;
import com.segura.app.entity.Cliente;
import com.segura.app.service.UserService;
import com.segura.app.service.ClienteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;
    private final ClienteService clienteService;

    public DataInitializer(UserService userService, ClienteService clienteService) {
        this.userService = userService;
        this.clienteService = clienteService;
    }

    @Override
    public void run(String... args) {
        // Crear usuarios de demo si no existen
        if (!userService.existsByUsername("admin")) {
            User admin = new User("admin", "admin123", "admin@appsegura.com", User.Role.ADMIN);
            userService.save(admin);
        }

        if (!userService.existsByUsername("user")) {
            User user = new User("user", "user123", "user@appsegura.com", User.Role.USER);
            userService.save(user);
        }

        // Crear clientes de demo si no existen
        if (clienteService.findAll().isEmpty()) {
            Cliente cliente1 = new Cliente("Juan Pérez", "juan.perez@email.com", "123456789", "Calle Principal 123");
            Cliente cliente2 = new Cliente("María García", "maria.garcia@email.com", "987654321", "Avenida Central 456");
            Cliente cliente3 = new Cliente("Carlos López", "carlos.lopez@email.com", "555666777", null);
            
            clienteService.save(cliente1);
            clienteService.save(cliente2);
            clienteService.save(cliente3);
        }
    }
}