package com.example.pizzerialili;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;

public class ControllerInicioCliente {

    // Para que la pantalla de bienvenida pueda cambiar de seccion
    private static ControllerInicioCliente instancia;

    @FXML
    private VBox drawer;
    FontIcon iconoInicio = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon iconoCarta = new FontIcon(FontAwesomeSolid.BOOK_OPEN);
    FontIcon iconoPedidos = new FontIcon(FontAwesomeSolid.SHOPPING_CART);
    FontIcon iconoPerfil = new FontIcon(FontAwesomeSolid.USER_CIRCLE);
    FontIcon iconoCerrar = new FontIcon(FontAwesomeSolid.SIGN_OUT_ALT);

    @FXML
    Button btnInicio, btnCarta, btnMisPedidos, btnPerfil, btnCerrar;

    @FXML
    private StackPane contenedorContenido;

    public static ControllerInicioCliente getInstancia() {
        return instancia;
    }

    @FXML
    public void initialize() {
        instancia = this;

        drawer.setVisible(false);
        drawer.managedProperty().bind(drawer.visibleProperty());

        iconoInicio.setIconSize(18);
        iconoInicio.setIconColor(Color.WHITE);

        iconoCarta.setIconSize(18);
        iconoCarta.setIconColor(Color.WHITE);

        iconoPedidos.setIconSize(18);
        iconoPedidos.setIconColor(Color.WHITE);

        iconoPerfil.setIconSize(18);
        iconoPerfil.setIconColor(Color.WHITE);

        iconoCerrar.setIconSize(18);
        iconoCerrar.setIconColor(Color.WHITE);

        btnInicio.setGraphic(iconoInicio);
        btnCarta.setGraphic(iconoCarta);
        btnMisPedidos.setGraphic(iconoPedidos);
        btnPerfil.setGraphic(iconoPerfil);
        btnCerrar.setGraphic(iconoCerrar);

        mostrarInicio();
    }

    @FXML
    public void mostrarDrawer() {

        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);

    }

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            contenedorContenido.getChildren().clear();

            contenedorContenido.getChildren().add(vista);
        } catch (IOException e) {
            System.out.println("No se ha podido cargar la pantalla.\n" + e.getMessage());
        }

    }

    @FXML
    public void mostrarInicio() {

        cargarVista("/com/example/pizzerialili/cliente-bienvenida.fxml");
    }

    @FXML
    public void mostrarCarta() {

        cargarVista("/com/example/pizzerialili/carta.fxml");
    }

    @FXML
    public void mostrarMisPedidos() {

        cargarVista("/com/example/pizzerialili/mis-pedidos.fxml");
    }

    @FXML
    public void mostrarPerfil() {

        cargarVista("/com/example/pizzerialili/perfil.fxml");
    }

    @FXML
    private void cerrarSesion(ActionEvent actionEvent) throws IOException {

        ControllerLogin.usuarioActual = null;

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/pizzerialili/inicio-sesion.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 650, 500);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setTitle("Bella Pizza");
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();
    }

    public void cerrarDrawer(MouseEvent mouseEvent) {

        if (drawer.isVisible()) {

            drawer.setVisible(false);
        }
    }
}
