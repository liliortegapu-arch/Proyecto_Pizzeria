package com.example.pizzerialili;

import com.example.pizzerialili.entity.UsuarioEntity;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.UsuarioDAO;

public class ControllerLogin {
    public static UsuarioEntity usuarioActual;

    private UsuarioDAO usuarioDAO = new UsuarioDAO(new ConexionBD());


    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtContrasenia;

    @FXML
    public void botonEntrar(ActionEvent actionEvent) throws IOException {

        try {
            if (txtUsuario.getText().isEmpty() || txtContrasenia.getText().isEmpty()) {
                System.out.println("Introduce el usuario y la contraseña.");
                return;
            }

            UsuarioEntity usuario = usuarioDAO.consultarPorUsuario(txtUsuario.getText());

            if (usuario == null || !usuario.getPassword().equals(txtContrasenia.getText())) {
                System.out.println("Usuario o contraseña incorrectos.");
                return;
            }

            if (!usuario.isActivo()) {
                System.out.println("Tu cuenta está dada de baja.");
                return;
            }

            usuarioActual = usuario;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return;
        }

        // Propietario -> panel de administracion, cliente -> su panel personal
        String ruta = "/com/example/pizzerialili/inicio-cliente.fxml";
        String titulo = "Bella Pizza - Cliente";

        if (usuarioActual.esPropietario()) {
            ruta = "/com/example/pizzerialili/inicio-programa.fxml";
            titulo = "Bella Pizza - Propietario";
        }

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(ruta));

        Scene scene = new Scene(fxmlLoader.load(), 900, 600);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setTitle(titulo);
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    public void botonRegistrarse(ActionEvent actionEvent) throws IOException {


        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/pizzerialili/usuario-registro.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 650, 500);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setTitle("Registro de usuarios");
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();

    }
}
