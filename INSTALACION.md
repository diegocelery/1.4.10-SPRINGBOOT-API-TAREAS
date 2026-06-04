# Guía de Instalación

## Prerequisitos

### 1. Verificar Java JDK 21
```bash
java -version
```

Deberías ver algo como:
```
java version "21.x.x" ...
```

### 2. Instalar Maven

Maven es necesario para compilar y ejecutar los tests del proyecto.

#### Opción A: Descargar Maven directamente

1. Descarga Maven desde https://maven.apache.org/download.cgi
2. Extrae el archivo en una carpeta (ej: `C:\maven`)
3. Agrega el path de Maven al PATH de Windows:
   - Abre "Variables de entorno" en Windows
   - Agrega `C:\maven\bin` al PATH
4. Verifica la instalación:
   ```bash
   mvn -version
   ```

#### Opción B: Usar Chocolatey (si está instalado)
```bash
choco install maven
```

#### Opción C: Usar Windows Package Manager
```bash
winget install Apache.Maven
```

### 3. Verificar Maven
```bash
mvn -version
```

## Ejecución del Proyecto

Una vez Maven esté instalado, ejecuta los siguientes comandos:

### Compilar
```bash
mvn clean compile
```

### Ejecutar tests
```bash
mvn test
```

### Ejecutar la aplicación
```bash
mvn spring-boot:run
```

## Solución de Problemas

### Maven no se reconoce como comando
- Verifica que Maven está instalado correctamente
- Verifica que el PATH de Windows incluye la carpeta `bin` de Maven
- Reinicia la terminal/PowerShell

### Error de Java version
- Asegúrate que Java 21 JDK está instalado (no JRE)
- Verifica que JAVA_HOME está configurado correctamente:
  ```bash
  $env:JAVA_HOME
  ```

### Error descargando dependencias
- Verifica tu conexión a internet
- Intenta limpiar el cache de Maven:
  ```bash
  mvn clean
  ```
