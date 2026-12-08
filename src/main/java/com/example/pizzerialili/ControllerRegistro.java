package com.example.pizzerialili;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;
import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.UsuarioDAO;
import com.example.pizzerialili.entity.UsuarioEntity;

public class ControllerRegistro {
    private UsuarioDAO usuarioDAO = new UsuarioDAO(new ConexionBD());


    @FXML
    FontIcon iconoN = new FontIcon(FontAwesomeSolid.ID_CARD);
    FontIcon iconoU = new FontIcon(FontAwesomeSolid.USER);
    FontIcon iconoC = new FontIcon(FontAwesomeSolid.ENVELOPE);
    FontIcon iconoP = new FontIcon(FontAwesomeSolid.LOCK);
    FontIcon iconoV = new FontIcon(FontAwesomeSolid.LOCK);

    @FXML
    Button iconoNomApe, iconoUsuario, iconoCorreo, iconoContrasenia, iconoConValidar;

    @FXML
    private TextField txtNombre, txtUsuario, txtCorreo;

    @FXML
    private PasswordField txtContrasenia, txtConfirmar;

    @FXML
    private StackPane contenedorContenido;

    @FXML
    public void initialize() {

        iconoN.setIconSize(18);
        iconoN.setIconColor(Color.RED);

        iconoU.setIconSize(18);
        iconoU.setIconColor(Color.RED);

        iconoC.setIconSize(18);
        iconoC.setIconColor(Color.RED);

        iconoP.setIconSize(18);
        iconoP.setIconColor(Color.RED);

        iconoV.setIconSize(18);
        iconoV.setIconColor(Color.RED);

        iconoNomApe.setGraphic(iconoN);
        iconoUsuario.setGraphic(iconoU);
        iconoCorreo.setGraphic(iconoC);
        iconoContrasenia.setGraphic(iconoP);
        iconoConValidar.setGraphic(iconoV);


    }


    public void botonRegistrarse(ActionEvent actionEvent) throws IOException {

        try {
            String nombre = txtNombre.getText().trim();
            String usuario = txtUsuario.getText().trim();
            String correo = txtCorreo.getText().trim();
            String password = txtContrasenia.getText();

            if (nombre.isEmpty() || usuario.isEmpty() || correo.isEmpty() || password.isEmpty()) {
                System.out.println("Rellena todos los campos.");
                return;
            }
            if (!password.equals(txtConfirmar.getText())) {
                System.out.println("Las contraseñas no coinciden.");
                return;
            }
            if (usuarioDAO.consultarPorUsuario(usuario) != null) {
                System.out.println("Ese usuario ya existe.");
                return;
            }

            UsuarioEntity nuevo = new UsuarioEntity(0, nombre, usuario, correo, password, "cliente", true);
            boolean res = usuarioDAO.registrarCliente(nuevo);

            if (res) {
                System.out.println("Cuenta creada correctamente. Ya puedes iniciar sesión.");
                botonVolver(actionEvent);
            } else {
                System.out.println("No se ha podido crear la cuenta.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void botonVolver(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/pizzerialili/inicio-sesion.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 650, 500);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();
    }
}
