module org.example.sistema_hospital {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.sistema_hospital to javafx.fxml;
    exports org.example.sistema_hospital;
}