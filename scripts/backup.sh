#!/bin/bash

# Script de backup automático para MySQL
# Uso: ./backup.sh

set -e

# Configuración
DB_HOST=${DB_HOST:-localhost}
DB_PORT=${DB_PORT:-3306}
DB_NAME=${DB_NAME:-app_segura}
DB_USER=${DB_USER:-root}
DB_PASSWORD=${DB_PASSWORD:-password}

BACKUP_DIR="./backups"
DATE=$(date +"%Y%m%d_%H%M%S")
BACKUP_FILE="$BACKUP_DIR/backup_${DB_NAME}_${DATE}.sql"

# Crear directorio de backups si no existe
mkdir -p $BACKUP_DIR

echo "🔄 Iniciando backup de la base de datos..."
echo "📅 Fecha: $(date)"
echo "🗄️  Base de datos: $DB_NAME"
echo "📁 Archivo: $BACKUP_FILE"

# Realizar backup
mysqldump -h $DB_HOST -P $DB_PORT -u $DB_USER -p$DB_PASSWORD \
    --single-transaction \
    --routines \
    --triggers \
    --add-drop-table \
    --add-locks \
    --create-options \
    --disable-keys \
    --extended-insert \
    --quick \
    --lock-tables=false \
    $DB_NAME > $BACKUP_FILE

# Comprimir backup
gzip $BACKUP_FILE

echo "✅ Backup completado: ${BACKUP_FILE}.gz"
echo "📊 Tamaño: $(du -h ${BACKUP_FILE}.gz | cut -f1)"

# Limpiar backups antiguos (mantener últimos 7 días)
find $BACKUP_DIR -name "backup_${DB_NAME}_*.sql.gz" -mtime +7 -delete

echo "🧹 Backups antiguos eliminados"
echo "📋 Backups disponibles:"
ls -la $BACKUP_DIR/backup_${DB_NAME}_*.sql.gz 2>/dev/null || echo "No hay backups disponibles"

echo "🎉 Proceso de backup finalizado"