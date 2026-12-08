package com.example.pizzerialili;

import javafx.scene.control.Button;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import javafx.scene.paint.Color;
import com.example.pizzerialili.Iconos;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ControllerClienteBienvenida {

    @FXML
    private Button btnIrCarta, btnIrPedidos, btnIrPerfil;


    @FXML
    private Label lblBienvenida;

    @FXML
    private void initialize() {
        btnIrCarta.setGraphic(Iconos.crear(FontAwesomeSolid.PIZZA_SLICE, 40, Color.WHITE));
        btnIrPedidos.setGraphic(Iconos.crear(FontAwesomeSolid.SHOPPING_CART, 40, Color.WHITE));
        btnIrPerfil.setGraphic(Iconos.crear(FontAwesomeSolid.USER_CIRCLE, 40, Color.WHITE));

        lblBienvenida.setText("¡Bienvenido a Bella Pizza, " + ControllerLogin.usuarioActual.getNombre() + "!");
    }

    @FXML
    private void irCarta() {
        ControllerInicioCliente.getInstancia().mostrarCarta();
    }

    @FXML
    private void irPedidos() {
        ControllerInicioCliente.getInstancia().mostrarMisPedidos();
    }

    @FXML
    private void irPerfil() {
        ControllerInicioCliente.getInstancia().mostrarPerfil();
    }
}
