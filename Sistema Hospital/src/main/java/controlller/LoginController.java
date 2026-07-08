package controlller;

import dao.usuarioDAO;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;

import java.awt.*;

public class LoginController {

    @FXML
    TextField usuario;


    @FXML
    PasswordField clave;



    usuarioDAO dao=new usuarioDAO();

}
