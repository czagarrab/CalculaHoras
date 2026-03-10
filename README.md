# CalculaHoras

Calculadora de horas, minutos y segundos con interfaz gráfica JavaFX.

## 🚀 Actualización a JavaFX Moderno

El proyecto ha sido actualizado de Java 8 con JavaFX integrado a:
- **Java 17 LTS** (o superior)
- **JavaFX 21** (modular e independiente)
- **Maven** como sistema de construcción

## 📋 Requisitos Previos

- **JDK 17** o superior ([Descargar OpenJDK](https://adoptium.net/))
- **Apache Maven 3.6+** ([Descargar Maven](https://maven.apache.org/download.cgi))

Verificar instalación:
```bash
java -version
mvn -version
```

## 🔧 Construcción y Ejecución

### ⚡ Forma Recomendada: Maven (JavaFX Plugin)

Esta es la forma más simple y confiable de ejecutar la aplicación:

```bash
mvn javafx:run
```

O usa los scripts incluidos:
- **`run.bat`** - Ejecuta la aplicación (con verificación de errores)
- **`run-fast.bat`** - Ejecuta sin recompilar (más rápido si ya compilaste)

### 📦 Compilar el Proyecto

Para compilar el proyecto y generar los archivos .class:

```bash
mvn clean compile
```

Para compilar y crear el JAR:

```bash
mvn clean package
```

O usa el script:
```bash
build.bat
```

Esto genera dos JARs en `target/`:
- `calculahoras-2.0.jar` - JAR básico
- `calculahoras-2.0-shaded.jar` - JAR con todas las dependencias

> **Nota**: Debido a cómo funciona el sistema de módulos de JavaFX, ejecutar directamente con `java -jar` requiere configuración adicional. Recomendamos usar `mvn javafx:run` o crear un instalador nativo.

### 🎯 Crear Aplicación Standalone (Opcional)

Para distribuir la aplicación sin requerir Maven:

1. Crear imagen runtime con jlink:
```bash
mvn javafx:jlink
```

2. La imagen se genera en `target/image/`

3. Ejecutar desde la imagen:
```bash
target\image\bin\calculahoras
```

### Crear instalador nativo de Windows
```bash
create-installer.bat
```

El instalador se genera en: `target/dist/`

## 📦 Estructura del Proyecto

```
CalculaHoras/
├── src/
│   ├── module-info.java          # Descriptor del módulo Java
│   └── calculahoras/
│       ├── App.java               # Aplicación principal y controlador
│       ├── model/                 # Clases del modelo
│       │   ├── Calculo.java
│       │   └── Time.java
│       └── view/                  # Vistas FXML y CSS
│           ├── Calculadora.fxml
│           └── main.css
├── pom.xml                        # Configuración Maven
├── run.bat                        # Script para ejecutar
├── build.bat                      # Script para compilar
└── create-installer.bat           # Script para crear instalador
```

## 🎯 Características

- Suma y resta de tiempos en formato HH:MM:SS
- Historial de operaciones
- Soporte para entrada por teclado y mouse
- Interfaz moderna con Material Design
- Manejo de tiempos negativos

## 🛠️ Comandos Maven Útiles

| Comando | Descripción |
|---------|-------------|
| `mvn clean` | Limpiar compilaciones anteriores |
| `mvn compile` | Compilar el código fuente |
| `mvn package` | Crear JARs (básico y shaded) |
| `mvn javafx:run` | **Ejecutar la aplicación** ⭐ |
| `mvn javafx:jlink` | Crear imagen runtime standalone |

## 🔍 Solución de Problemas

### Error: "Module name not found"
Este es solo un warning y no afecta la ejecución. Puedes ignorarlo.

### Error: "JavaFX runtime components are missing"
Esto ocurre al intentar ejecutar el JAR con `java -jar`.

**Solución**: Usa `mvn javafx:run` en su lugar.

### Error: "class file version 61.0"
Tu versión de Java es muy antigua. Necesitas Java 17 o superior.

**Solución**:
1. Descarga Java 17+ de [Adoptium](https://adoptium.net/)
2. Verifica la instalación: `java -version`
3. Si Maven usa una versión diferente, configura `JAVA_HOME`

## 📝 Notas de Migración

### Cambios principales:
1. **Sistema de módulos**: Se agregó `module-info.java` para Java 9+
2. **JavaFX separado**: Ahora se usa como dependencia externa vía Maven
3. **FXML actualizado**: Cambiado de `javafx/8` a `javafx/21`
4. **Encoding UTF-8**: Configurado explícitamente para evitar problemas de codificación

### Compatibilidad:
- El código fuente es 100% compatible
- No se requieren cambios en la lógica de negocio
- La interfaz gráfica funciona idénticamente

## 👤 Autor

Desarrollado por: Christian Zagarra

## 📄 Versión

- **V1.0**: Versión original con Java 8
- **V2.0**: Migración a JavaFX moderno (Java 17 + JavaFX 21)
