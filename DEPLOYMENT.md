# 🚀 Guía de Implementación Manual - App Segura

## Prerrequisitos del Sistema

### Software Requerido
- **Java 11+** (OpenJDK recomendado)
- **Maven 3.6+**
- **MySQL 8.0+**
- **Git** (para clonar el repositorio)

### Verificación de Prerrequisitos
```bash
java -version
mvn -version
mysql --version
```

## Configuración de Base de Datos

### 1. Instalación MySQL
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install mysql-server

# CentOS/RHEL
sudo yum install mysql-server
```

### 2. Configuración Inicial
```sql
-- Conectar como root
mysql -u root -p

-- Crear base de datos
CREATE DATABASE app_segura CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Crear usuario específico
CREATE USER 'appuser'@'localhost' IDENTIFIED BY 'apppassword';
GRANT ALL PRIVILEGES ON app_segura.* TO 'appuser'@'localhost';
FLUSH PRIVILEGES;

-- Verificar creación
SHOW DATABASES;
SELECT User, Host FROM mysql.user WHERE User = 'appuser';
```

## Implementación de la Aplicación

### 1. Clonar Repositorio
```bash
git clone <repository-url>
cd develop-app-segura
```

### 2. Configurar Variables de Entorno
```bash
# Crear archivo .env
cp .env.example .env

# Editar configuración
nano .env
```

**Contenido del .env:**
```bash
# Base de datos
DB_HOST=localhost
DB_PORT=3306
DB_NAME=app_segura
DB_USER=appuser
DB_PASSWORD=apppassword

# Aplicación
PORT=8080
SPRING_PROFILES_ACTIVE=prod

# Usuarios admin
ADMIN_USER=admin
ADMIN_PASSWORD=SecurePassword123!
```

### 3. Compilación
```bash
# Limpiar y compilar
mvn clean compile

# Ejecutar tests
mvn test

# Generar JAR
mvn clean package -DskipTests
```

### 4. Ejecución
```bash
# Desarrollo
mvn spring-boot:run

# Producción
java -jar target/app-segura-1.0.0.jar
```

## Configuración para Producción

### 1. Configuración SSL/TLS
```bash
# Generar certificado autofirmado (desarrollo)
keytool -genkeypair -alias appsegura -keyalg RSA -keysize 2048 \
  -storetype PKCS12 -keystore keystore.p12 -validity 3650

# Mover certificado
mv keystore.p12 src/main/resources/
```

**Actualizar application.yml:**
```yaml
server:
  ssl:
    enabled: true
    key-store: classpath:keystore.p12
    key-store-password: changeit
    key-store-type: PKCS12
    key-alias: appsegura
  port: 8443
```

### 2. Configuración de Firewall
```bash
# Ubuntu/Debian
sudo ufw allow 8080/tcp
sudo ufw allow 8443/tcp
sudo ufw enable

# CentOS/RHEL
sudo firewall-cmd --permanent --add-port=8080/tcp
sudo firewall-cmd --permanent --add-port=8443/tcp
sudo firewall-cmd --reload
```

### 3. Servicio Systemd
```bash
# Crear archivo de servicio
sudo nano /etc/systemd/system/app-segura.service
```

**Contenido del servicio:**
```ini
[Unit]
Description=App Segura Spring Boot Application
After=network.target

[Service]
Type=simple
User=appuser
ExecStart=/usr/bin/java -jar /opt/app-segura/app-segura-1.0.0.jar
Restart=always
RestartSec=10
StandardOutput=syslog
StandardError=syslog
SyslogIdentifier=app-segura
Environment=SPRING_PROFILES_ACTIVE=prod

[Install]
WantedBy=multi-user.target
```

```bash
# Habilitar y iniciar servicio
sudo systemctl daemon-reload
sudo systemctl enable app-segura
sudo systemctl start app-segura
sudo systemctl status app-segura
```

## Configuración con Docker

### 1. Construcción de Imagen
```bash
# Construir imagen
docker build -t app-segura:latest .

# Verificar imagen
docker images | grep app-segura
```

### 2. Despliegue con Docker Compose
```bash
# Iniciar servicios
docker-compose up -d

# Verificar estado
docker-compose ps

# Ver logs
docker-compose logs -f app
```

## Verificación de Implementación

### 1. Health Checks
```bash
# Verificar aplicación
curl -k https://localhost:8443/actuator/health

# Verificar base de datos
mysql -u appuser -p app_segura -e "SHOW TABLES;"
```

### 2. Tests de Funcionalidad
```bash
# Login test
curl -X POST https://localhost:8443/login \
  -d "username=admin&password=admin123" \
  -H "Content-Type: application/x-www-form-urlencoded"

# API test
curl -k https://localhost:8443/clientes \
  -H "Authorization: Basic YWRtaW46YWRtaW4xMjM="
```

## Monitoreo y Logs

### 1. Configuración de Logs
```bash
# Crear directorio de logs
sudo mkdir -p /var/log/app-segura
sudo chown appuser:appuser /var/log/app-segura

# Configurar logrotate
sudo nano /etc/logrotate.d/app-segura
```

**Contenido logrotate:**
```
/var/log/app-segura/*.log {
    daily
    missingok
    rotate 30
    compress
    delaycompress
    notifempty
    create 644 appuser appuser
}
```

### 2. Monitoreo con Systemd
```bash
# Ver logs en tiempo real
sudo journalctl -u app-segura -f

# Ver logs de errores
sudo journalctl -u app-segura -p err
```

## Backup y Recuperación

### 1. Backup de Base de Datos
```bash
# Script de backup automático
#!/bin/bash
DATE=$(date +%Y%m%d_%H%M%S)
mysqldump -u appuser -p app_segura > backup_${DATE}.sql
gzip backup_${DATE}.sql
```

### 2. Backup de Aplicación
```bash
# Backup completo
tar -czf app-segura-backup-$(date +%Y%m%d).tar.gz \
  /opt/app-segura/ \
  /etc/systemd/system/app-segura.service \
  /var/log/app-segura/
```

## Solución de Problemas

### Problemas Comunes

**Error de conexión a MySQL:**
```bash
# Verificar servicio MySQL
sudo systemctl status mysql

# Verificar conectividad
mysql -u appuser -p -h localhost app_segura
```

**Puerto ocupado:**
```bash
# Verificar puertos en uso
sudo netstat -tlnp | grep :8080

# Cambiar puerto en application.yml
server.port: 8081
```

**Permisos de archivos:**
```bash
# Corregir permisos
sudo chown -R appuser:appuser /opt/app-segura/
sudo chmod +x /opt/app-segura/app-segura-1.0.0.jar
```

## Configuración de Producción Avanzada

### 1. Proxy Reverso con Nginx
```nginx
server {
    listen 80;
    server_name tu-dominio.com;
    return 301 https://$server_name$request_uri;
}

server {
    listen 443 ssl;
    server_name tu-dominio.com;
    
    ssl_certificate /path/to/certificate.crt;
    ssl_certificate_key /path/to/private.key;
    
    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

### 2. Configuración de Memoria JVM
```bash
# Variables de entorno para producción
export JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC"
java $JAVA_OPTS -jar app-segura-1.0.0.jar
```

## Checklist de Implementación

- [ ] Java 11+ instalado y configurado
- [ ] MySQL 8.0+ instalado y configurado
- [ ] Base de datos y usuario creados
- [ ] Variables de entorno configuradas
- [ ] Aplicación compilada exitosamente
- [ ] Tests ejecutados sin errores
- [ ] SSL/TLS configurado (producción)
- [ ] Firewall configurado
- [ ] Servicio systemd creado
- [ ] Logs configurados
- [ ] Backup automatizado configurado
- [ ] Health checks funcionando
- [ ] Documentación actualizada

## Contacto y Soporte

Para problemas de implementación:
- Revisar logs: `/var/log/app-segura/`
- Verificar configuración: `application.yml`
- Consultar documentación: `README.md`