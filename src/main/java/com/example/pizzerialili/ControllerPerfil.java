package com.example.pizzerialili;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import javafx.scene.paint.Color;
import com.example.pizzerialili.Iconos;
import com.example.pizzerialili.entity.UsuarioEntity;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.UsuarioDAO;

// Mi perfil (lo usan tanto el propietario como el cliente)
public class ControllerPerfil {
    private UsuarioDAO usuarioDAO = new UsuarioDAO(new ConexionBD());


    @FXML
    private Button btnGuardar;


    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtUsuario;

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private void initialize() {
        btnGuardar.setGraphic(Iconos.crear(FontAwesomeSolid.SAVE, 16, Color.WHITE));


        UsuarioEntity usuario = ControllerLogin.usuarioActual;

        txtNombre.setText(usuario.getNombre());
        txtUsuario.setText(usuario.getUsuario());
        txtEmail.setText(usuario.getEmail());
    }

    @FXML
    private void guardarCambios() {

        UsuarioEntity usuario = ControllerLogin.usuarioActual;

        try {
            String password = usuario.getPassword();
            if (!txtPassword.getText().isEmpty()) {
                password = txtPassword.getText();
            }
            UsuarioEntity actualizado = new UsuarioEntity(usuario.getId(), txtNombre.getText(),
                    txtUsuario.getText(), txtEmail.getText(), password, usuario.getTipo(), usuario.isActivo());
            boolean res = usuarioDAO.modificarUsuario(actualizado);

            if (res) {
                // Se vuelve a cargar el usuario para que la sesion tenga los datos nuevos
                ControllerLogin.usuarioActual = usuarioDAO.consultarPorId(usuario.getId());
                txtPassword.clear();
                System.out.println("Datos actualizados correctamente.");
            } else {
                System.out.println("No se han podido guardar los cambios.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
