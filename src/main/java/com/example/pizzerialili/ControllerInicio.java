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

public class ControllerInicio {

    @FXML
    private VBox drawer;
    FontIcon iconoInicio = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon iconoPizzas = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon iconoClientes = new FontIcon(FontAwesomeSolid.USERS);
    FontIcon iconoTopPedidos = new FontIcon(FontAwesomeSolid.TROPHY);
    FontIcon iconoPedidos = new FontIcon(FontAwesomeSolid.CLIPBOARD_LIST);
    FontIcon iconoPerfil = new FontIcon(FontAwesomeSolid.USER_CIRCLE);
    FontIcon iconoCerrar = new FontIcon(FontAwesomeSolid.SIGN_OUT_ALT);

    @FXML
    Button btnInicio, btonPizzas, btnClientes,btnTopClientes,btnPedidos,btnPerfil,btnCerrar;

    @FXML
    private StackPane contenedorContenido;

    @FXML
    public void initialize() {
        drawer.setVisible(false);
        drawer.managedProperty().bind(drawer.visibleProperty());

        iconoInicio.setIconSize(18);
        iconoInicio.setIconColor(Color.WHITE);

        iconoPizzas.setIconSize(18);
        iconoPizzas.setIconColor(Color.WHITE);

        iconoClientes.setIconSize(18);
        iconoClientes.setIconColor(Color.WHITE);

        iconoTopPedidos.setIconSize(18);
        iconoTopPedidos.setIconColor(Color.WHITE);

        iconoPedidos.setIconSize(18);
        iconoPedidos.setIconColor(Color.WHITE);

        iconoPerfil.setIconSize(18);
        iconoPerfil.setIconColor(Color.WHITE);

        iconoCerrar.setIconSize(18);
        iconoCerrar.setIconColor(Color.WHITE);

        btnInicio.setGraphic(iconoInicio);
        btonPizzas.setGraphic(iconoPizzas);
        btnClientes.setGraphic(iconoClientes);
        btnTopClientes.setGraphic(iconoTopPedidos);
        btnPedidos.setGraphic(iconoPedidos);
        btnPerfil.setGraphic(iconoPerfil);
        btnCerrar.setGraphic(iconoCerrar);

        // Al entrar se muestra el resumen de la pizzeria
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
    private void mostrarInicio() {

        cargarVista("/com/example/pizzerialili/panel-inicio.fxml");
    }

    @FXML
    private void mostrarPizzas() {

        cargarVista("/com/example/pizzerialili/pizzas.fxml");
    }

    @FXML
    private void mostrarClientes() {

        cargarVista("/com/example/pizzerialili/clientes.fxml");
    }

    @FXML
    private void mostrarTopClientes() {

        cargarVista("/com/example/pizzerialili/top-clientes.fxml");
    }

    @FXML
    private void mostrarPedidos() {

        cargarVista("/com/example/pizzerialili/pedidos.fxml");
    }

    @FXML
    private void mostrarPerfil() {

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
