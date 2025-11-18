#!/bin/bash
# Script para crear el proyecto Angular de HumanManagement
# Ejecutar este script desde la carpeta frontend
# chmod +x create-angular-project.sh && ./create-angular-project.sh

echo "========================================"
echo " HumanManagement - Setup Frontend"
echo "========================================"
echo ""

# Verificar si Node.js está instalado
echo "Verificando instalaciones..."
if ! command -v node &> /dev/null; then
    echo "[ERROR] Node.js no está instalado."
    echo "Por favor instala Node.js desde: https://nodejs.org/"
    exit 1
fi

# Verificar si npm está instalado
if ! command -v npm &> /dev/null; then
    echo "[ERROR] npm no está instalado."
    exit 1
fi

# Verificar si Angular CLI está instalado
if ! command -v ng &> /dev/null; then
    echo "[ADVERTENCIA] Angular CLI no está instalado."
    read -p "¿Deseas instalar Angular CLI globalmente? (s/n): " install_cli
    if [ "$install_cli" = "s" ] || [ "$install_cli" = "S" ]; then
        echo "Instalando Angular CLI..."
        npm install -g @angular/cli@latest
    else
        echo "Angular CLI es necesario para continuar."
        exit 1
    fi
fi

echo ""
echo "Versiones instaladas:"
node --version
npm --version
ng version | grep "Angular CLI"
echo ""

# Preguntar el nombre del proyecto
echo "========================================"
read -p "Nombre del proyecto (human-management-app): " project_name
project_name=${project_name:-human-management-app}

echo ""
echo "Creando proyecto Angular: $project_name"
echo "Este proceso puede tardar varios minutos..."
echo ""

# Crear el proyecto Angular
ng new $project_name --routing=true --style=scss --skip-git=true --strict=true --package-manager=npm

if [ $? -ne 0 ]; then
    echo "[ERROR] Hubo un problema creando el proyecto."
    exit 1
fi

echo ""
echo "========================================"
echo "Proyecto creado exitosamente!"
echo "========================================"
echo ""

# Entrar al directorio del proyecto
cd $project_name

echo ""
echo "========================================"
echo "Instalando Angular Material..."
echo "========================================"
ng add @angular/material --skip-confirmation

echo ""
echo "========================================"
echo "Instalando dependencias adicionales..."
echo "========================================"

# Instalar dependencias adicionales
npm install date-fns

echo ""
echo "========================================"
echo "Creando estructura de carpetas..."
echo "========================================"

# Crear estructura de carpetas
mkdir -p src/app/core/services
mkdir -p src/app/core/models
mkdir -p src/app/core/guards
mkdir -p src/app/core/interceptors

mkdir -p src/app/shared/components
mkdir -p src/app/shared/directives
mkdir -p src/app/shared/pipes
mkdir -p src/app/shared/utils

mkdir -p src/app/features/employees
mkdir -p src/app/features/departments
mkdir -p src/app/features/dashboard

mkdir -p src/app/layout/header
mkdir -p src/app/layout/sidebar
mkdir -p src/app/layout/footer

mkdir -p src/environments

echo ""
echo "Creando archivos de entorno..."

# Crear archivo environment.ts
cat > src/environments/environment.ts << 'EOF'
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080'
};
EOF

# Crear archivo environment.prod.ts
cat > src/environments/environment.prod.ts << 'EOF'
export const environment = {
  production: true,
  apiUrl: 'http://localhost:8080'
};
EOF

echo ""
echo "========================================"
echo "Configuración completada!"
echo "========================================"
echo ""
echo "Próximos pasos:"
echo "1. cd $project_name"
echo "2. ng serve"
echo "3. Abrir http://localhost:4200 en tu navegador"
echo ""
echo "Para más información, consulta el archivo README.md"
echo ""

