@echo off
REM Script para crear el proyecto Angular de HumanManagement
REM Ejecutar este script desde la carpeta frontend

echo ========================================
echo  HumanManagement - Setup Frontend
echo ========================================
echo.

REM Verificar si Node.js está instalado
echo Verificando instalaciones...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Node.js no está instalado.
    echo Por favor instala Node.js desde: https://nodejs.org/
    pause
    exit /b 1
)

REM Verificar si npm está instalado
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] npm no está instalado.
    pause
    exit /b 1
)

REM Verificar si Angular CLI está instalado
ng version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ADVERTENCIA] Angular CLI no está instalado.
    echo.
    set /p install_cli="¿Deseas instalar Angular CLI globalmente? (S/N): "
    if /i "%install_cli%"=="S" (
        echo Instalando Angular CLI...
        npm install -g @angular/cli@latest
    ) else (
        echo Angular CLI es necesario para continuar.
        pause
        exit /b 1
    )
)

echo.
echo Versiones instaladas:
node --version
npm --version
ng version | findstr "Angular CLI"
echo.

REM Preguntar el nombre del proyecto
echo ========================================
echo.
set /p project_name="Nombre del proyecto (human-management-app): "
if "%project_name%"=="" set project_name=human-management-app

echo.
echo Creando proyecto Angular: %project_name%
echo Este proceso puede tardar varios minutos...
echo.

REM Crear el proyecto Angular
ng new %project_name% --routing=true --style=scss --skip-git=true --strict=true --package-manager=npm

if %errorlevel% neq 0 (
    echo [ERROR] Hubo un problema creando el proyecto.
    pause
    exit /b 1
)

echo.
echo ========================================
echo Proyecto creado exitosamente!
echo ========================================
echo.

REM Entrar al directorio del proyecto
cd %project_name%

echo.
echo ========================================
echo Instalando Angular Material...
echo ========================================
call ng add @angular/material --skip-confirmation

echo.
echo ========================================
echo Instalando dependencias adicionales...
echo ========================================

REM Instalar dependencias adicionales
call npm install date-fns

echo.
echo ========================================
echo Creando estructura de carpetas...
echo ========================================

REM Crear estructura de carpetas
mkdir src\app\core
mkdir src\app\core\services
mkdir src\app\core\models
mkdir src\app\core\guards
mkdir src\app\core\interceptors

mkdir src\app\shared
mkdir src\app\shared\components
mkdir src\app\shared\directives
mkdir src\app\shared\pipes
mkdir src\app\shared\utils

mkdir src\app\features
mkdir src\app\features\employees
mkdir src\app\features\departments
mkdir src\app\features\dashboard

mkdir src\app\layout
mkdir src\app\layout\header
mkdir src\app\layout\sidebar
mkdir src\app\layout\footer

mkdir src\environments

echo.
echo Creando archivos de entorno...

REM Crear archivo environment.ts
(
echo export const environment = {
echo   production: false,
echo   apiUrl: 'http://localhost:8080'
echo };
) > src\environments\environment.ts

REM Crear archivo environment.prod.ts
(
echo export const environment = {
echo   production: true,
echo   apiUrl: 'http://localhost:8080'
echo };
) > src\environments\environment.prod.ts

echo.
echo ========================================
echo Configuración completada!
echo ========================================
echo.
echo Próximos pasos:
echo 1. cd %project_name%
echo 2. ng serve
echo 3. Abrir http://localhost:4200 en tu navegador
echo.
echo Para más información, consulta el archivo README.md
echo.
pause

