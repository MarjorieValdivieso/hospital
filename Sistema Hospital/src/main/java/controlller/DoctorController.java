package controller;

import dao.DoctorDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class DoctorController {


    @FXML
    private TextField nombre;

    @FXML
    private TextField especialidad;


    DoctorDAO dao = new DoctorDAO();


    @FXML
    public void guardarDoctor(){

        String nom = nombre.getText();
        String esp = especialidad.getText();


        dao.guardar(nom, esp);


        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText("Doctor registrado correctamente");
        alerta.show();


        nombre.clear();
        especialidad.clear();

    }

}