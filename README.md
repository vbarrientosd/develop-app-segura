# 🛡️ App Segura - Sistema de Gestión de Clientes

**Práctica Académica - Maestría en Seguridad Informática**

Una aplicación web segura desarrollada con Spring Boot que implementa las mejores prácticas de seguridad para la gestión de clientes. Este proyecto demuestra la aplicación práctica de principios de seguridad informática en el desarrollo de software, cubriendo desde autenticación robusta hasta protección contra vulnerabilidades OWASP Top 10.

## 🎯 Características Principales

- **Autenticación y Autorización**: Login seguro con roles ADMIN y USER
- **Gestión de Clientes**: CRUD completo con validaciones robustas
- **Seguridad Implementada**: Protección contra vulnerabilidades comunes
- **Interfaz Moderna**: UI responsiva con Bootstrap 5

## 🔒 Características de Seguridad

### Autenticación y Autorización
- ✅ Contraseñas cifradas con BCrypt (factor 12)
- ✅ Control de acceso basado en roles (RBAC)
- ✅ Gestión segura de sesiones
- ✅ Logout seguro con invalidación de sesión

### Protección contra Vulnerabilidades
- ✅ **SQL Injection**: Consultas parametrizadas con JPA
- ✅ **XSS**: Sanitización de datos y escape automático en Thymeleaf
- ✅ **CSRF**: Protección habilitada (deshabilitada solo para desarrollo)
- ✅ **Clickjacking**: Headers X-Frame-Options configurados

### Headers de Seguridad
- ✅ **HSTS**: Strict Transport Security
- ✅ **CSP**: Content Security Policy
- ✅ **X-Content-Type-Options**: nosniff
- ✅ **X-XSS-Protection**: Habilitado
- ✅ **Referrer Policy**: Configurado

### Validación y Sanitización
- ✅ Validación de entrada con Bean Validation
- ✅ Sanitización automática de datos
- ✅ Patrones regex para validación de formatos

## 🚀 Inicio Rápido

### Prerrequisitos
- Java 11+
- Maven 3.6+
- MySQL 8.0+
- Docker (opcional)

### Instalación Local

1. **Clonar el repositorio**
```bash
git clone <repository-url>
cd develop-app-segura
```

2. **Configurar base de datos**
```sql
CREATE DATABASE app_segura;
CREATE USER 'appuser'@'localhost' IDENTIFIED BY 'apppassword';
GRANT ALL PRIVILEGES ON app_segura.* TO 'appuser'@'localhost';
```

3. **Configurar variables de entorno**
```bash
cp .env.example .env
# Editar .env con tus configuraciones
```

4. **Ejecutar la aplicación**
```bash
mvn spring-boot:run
```

### Instalación con Docker

1. **Usar Docker Compose**
```bash
docker-compose up -d
```

La aplicación estará disponible en: http://localhost:8080

## 👥 Usuarios de Demo

| Usuario | Contraseña | Rol   |
|---------|------------|-------|
| admin   | admin123   | ADMIN |
| user    | user123    | USER  |

## 🧪 Testing

### Ejecutar Tests
```bash
mvn test
```

### Análisis de Seguridad
```bash
# OWASP Dependency Check
mvn org.owasp:dependency-check-maven:check

# Trivy (con Docker)
trivy fs .
```

## 📊 CI/CD Pipeline

El proyecto incluye un pipeline de GitHub Actions que:

1. **Testing**: Ejecuta tests unitarios e integración
2. **Security Scan**: Análisis de vulnerabilidades con OWASP y Trivy
3. **Build**: Construcción de la aplicación
4. **Deploy**: Despliegue automatizado (configurar secrets)

### Secrets Requeridos
- `DOCKER_USERNAME`: Usuario de Docker Hub
- `DOCKER_PASSWORD`: Password de Docker Hub

## 🏗️ Arquitectura

```
src/
├── main/
│   ├── java/com/segura/app/
│   │   ├── config/          # Configuraciones de seguridad
│   │   ├── controller/      # Controladores REST y Web
│   │   ├── entity/          # Entidades JPA
│   │   ├── repository/      # Repositorios de datos
│   │   ├── service/         # Lógica de negocio
│   │   └── util/           # Utilidades
│   └── resources/
│       ├── templates/       # Plantillas Thymeleaf
│       └── static/         # Recursos estáticos
└── test/                   # Tests unitarios e integración
```

## 🔧 Configuración de Producción

### Variables de Entorno Importantes
```bash
# Base de datos
DB_HOST=tu-host-mysql
DB_USER=usuario-produccion
DB_PASSWORD=password-seguro

# Seguridad
SPRING_PROFILES_ACTIVE=prod
ADMIN_PASSWORD=password-muy-seguro

# SSL (recomendado)
SERVER_SSL_ENABLED=true
SERVER_SSL_KEY_STORE=classpath:keystore.p12
SERVER_SSL_KEY_STORE_PASSWORD=tu-password
```

### Recomendaciones de Producción
- ✅ Usar HTTPS/TLS
- ✅ Configurar firewall
- ✅ Monitoreo y logging
- ✅ Backups automáticos
- ✅ Actualizar dependencias regularmente

## 📝 API Endpoints

### Autenticación
- `GET /login` - Página de login
- `POST /login` - Procesar login
- `POST /logout` - Cerrar sesión

### Dashboard
- `GET /dashboard` - Panel principal

### Clientes
- `GET /clientes` - Listar clientes
- `GET /clientes/nuevo` - Formulario nuevo cliente
- `POST /clientes/guardar` - Guardar cliente
- `GET /clientes/editar/{id}` - Editar cliente
- `POST /clientes/eliminar/{id}` - Eliminar cliente (solo ADMIN)

## 🤝 Contribución

1. Fork el proyecto
2. Crear rama feature (`git checkout -b feature/nueva-caracteristica`)
3. Commit cambios (`git commit -am 'Agregar nueva característica'`)
4. Push a la rama (`git push origin feature/nueva-caracteristica`)
5. Crear Pull Request

## 📄 Licencia

Este proyecto es para fines académicos y de aprendizaje.

## 📚 Documentación Académica

Este proyecto incluye documentación especializada para diferentes aspectos:

- **[README.md](README.md)** - Documentación principal del proyecto
- **[DEPLOYMENT.md](DEPLOYMENT.md)** - Guía completa de implementación manual
- **[SECURITY_ASSESSMENT.md](SECURITY_ASSESSMENT.md)** - Evaluación detallada de seguridad
- **[INFORME_PRACTICA.md](INFORME_PRACTICA.md)** - Informe académico final

### Estructura del Proyecto
```
develop-app-segura/
├── src/main/java/com/segura/app/
│   ├── config/          # Configuraciones de seguridad
│   ├── controller/      # Controladores web
│   ├── entity/          # Entidades JPA
│   ├── repository/      # Repositorios de datos
│   ├── service/         # Lógica de negocio
│   └── util/           # Utilidades
├── src/main/resources/
│   ├── templates/       # Plantillas Thymeleaf
│   └── static/         # Recursos estáticos
├── src/test/           # Tests unitarios e integración
├── .github/workflows/  # Pipeline CI/CD
└── docs/              # Documentación adicional
```

## 🆘 Soporte

Para reportar bugs o solicitar características, crear un issue en el repositorio.

### Contacto Académico
- **Materia**: Implementación Segura de Aplicaciones
- **Programa**: Maestría en Seguridad Informática
- **Enfoque**: Desarrollo seguro con Spring Boot