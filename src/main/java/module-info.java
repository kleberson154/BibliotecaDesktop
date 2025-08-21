module org.kleberson.bibliotecav2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens org.kleberson.bibliotecav2 to javafx.fxml;
    exports org.kleberson.bibliotecav2;
    exports org.kleberson.bibliotecav2.controller;
    opens org.kleberson.bibliotecav2.controller to javafx.fxml;
}