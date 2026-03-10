# CalculaHoras - Instrucciones para Copilot

## Stack Tecnológico

- **Java 17 LTS** - Versión mínima requerida
- **JavaFX 21.0.2** - Framework UI modular (no integrado en JDK)
- **Maven** - Sistema de build y gestión de dependencias
- **FXML** - Declaración de vistas XML
- **CSS** - Estilos de interfaz

## Estructura del Proyecto

El proyecto sigue el patrón **MVC** (Model-View-Controller):

```
src/
├── module-info.java          # Descriptor del módulo Java
└── calculahoras/
    ├── App.java              # Controlador principal y Application JavaFX
    ├── model/                # Clases del modelo de dominio
    │   ├── Time.java         # Representación de tiempo (H:MM:SS)
    │   └── Calculo.java      # Operación de cálculo
    └── view/                 # Vistas y estilos
        ├── Calculadora.fxml  # Vista principal
        └── main.css          # Estilos CSS
```

## Convenciones de Código

### Idioma
- **Español** para nombres de variables, métodos y comentarios
- Clases pueden usar nombres en español descriptivos

### Estilo Java
- Constantes: `MAYUSCULAS_CON_GUIONES_BAJOS` (ej: `HORA_LONG`)
- Variables y métodos: `camelCase` (ej: `calcular`, `operando`)
- Clases: `PascalCase` (ej: `Time`, `Calculo`)

### Documentación
- Javadoc en todas las clases públicas
- Comentarios explicativos en lógica compleja

### Formato de tiempo
- Usar la clase `Time` para operaciones de tiempo
- Formato de salida: `HH:MM:SS` con ceros a la izquierda
- Almacenamiento interno en milisegundos (`long mills`)

## Patrones JavaFX

### Binding FXML
```java
@FXML
private TextField hourDisplay;

@FXML
protected void handleKeyboard(Event evt) {
    // Manejador de eventos
}
```

### Convenciones de métodos
- Manejadores de eventos: `handleXxx()` (ej: `handleKeyboard`, `handleButtonAction`)
- Métodos de acción: nombres descriptivos en español (ej: `calcular`, `limpiar`)

### Colecciones observables
- Usar `ObservableList` para datos vinculados a UI
- `FXCollections.observableArrayList()` para crear listas

### Ciclo de vida
- `Platform.exit()` para cerrar la aplicación correctamente
- `stage.setOnCloseRequest()` para manejar cierre de ventana

## Comandos de Build y Ejecución

### Maven (recomendado)
```bash
mvn javafx:run          # Ejecutar aplicación
mvn clean compile       # Compilar
mvn clean package       # Crear JAR
mvn javafx:jlink        # Crear imagen runtime standalone
```

### Scripts Windows
- `run.bat` - Ejecutar con verificación de errores
- `run-fast.bat` - Ejecutar sin recompilar
- `build.bat` - Compilar y crear JAR
- `create-installer.bat` - Crear instalador nativo Windows

## Dependencias Maven

Las dependencias JavaFX están en `pom.xml`:
- `javafx-controls` - Controles UI
- `javafx-fxml` - Soporte FXML
- `javafx-graphics` - Gráficos base

## Notas Importantes

1. **No usar** `java -jar` directamente - requiere configuración de módulos
2. **Preferir** `mvn javafx:run` para desarrollo
3. El proyecto usa **sistema de módulos de Java** (`module-info.java`)
4. Los recursos FXML y CSS deben estar en `src/calculahoras/view/`
