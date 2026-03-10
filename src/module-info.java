module calculahoras {
    // Módulos de JavaFX requeridos
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    // Exportar paquetes necesarios
    exports calculahoras;
    exports calculahoras.model;

    // Abrir paquetes para reflexión de FXML
    opens calculahoras to javafx.fxml;
    opens calculahoras.model to javafx.fxml;
}
