# Configurar Java 17
$env:JAVA_HOME="C:\Program Files\Java\jdk-17"
$env:PATH="C:\Program Files\Java\jdk-17\bin;$env:PATH"

# Verificar
java -version

# Ejecutar backend
cd demo
.\mvnw.cmd spring-boot:run