module org.example.sistema_hospital {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.sistema_hospital to javafx.fxml;
    exports org.example.sistema_hospital;
}