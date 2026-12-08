package com.example.pizzerialili;

import com.example.pizzerialili.entity.PizzaEntity;
import com.example.pizzerialili.entity.PedidoEntity;
import com.example.pizzerialili.entity.UsuarioEntity;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import com.example.pizzerialili.Imagenes;

import java.sql.SQLException;
import java.util.ArrayList;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.PedidoDAO;
import com.example.pizzerialili.dao.PizzaDAO;
import com.example.pizzerialili.dao.UsuarioDAO;

public class ControllerCarta {
    private PizzaDAO pizzaDAO = new PizzaDAO(new ConexionBD());
    private PedidoDAO pedidoDAO = new PedidoDAO(new ConexionBD());
    private UsuarioDAO usuarioDAO = new UsuarioDAO(new ConexionBD());


    @FXML
    private FlowPane panelPizzas;

    @FXML
    private void initialize() {

        try {
            ArrayList<PizzaEntity> carta = pizzaDAO.listarPizzasActivas();

            if (carta.isEmpty()) {
                panelPizzas.getChildren().add(new Label("Ahora mismo no hay pizzas disponibles."));
            }

            for (PizzaEntity pizza : carta) {
                panelPizzas.getChildren().add(crearTarjeta(pizza));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Tarjeta de una pizza: imagen, nombre, precio y boton Comprar
    private VBox crearTarjeta(PizzaEntity pizza) {

        VBox tarjeta = new VBox(8);
        tarjeta.getStyleClass().add("tarjeta-pizza");
        tarjeta.setAlignment(Pos.CENTER);

        Image imagen = Imagenes.cargar(pizza.getImagen());

        if (imagen != null) {
            ImageView vista = new ImageView(imagen);
            vista.setFitWidth(180);
            vista.setFitHeight(140);
            vista.setPreserveRatio(true);
            tarjeta.getChildren().add(vista);
        } else {
            // Si la pizza no tiene imagen se muestra el logo de la pizzeria
            ImageView logo = new ImageView(new Image(getClass().getResourceAsStream("/Imagen/PizzaInicio.png")));
            logo.setFitWidth(140);
            logo.setFitHeight(140);
            logo.setPreserveRatio(true);
            tarjeta.getChildren().add(logo);
        }

        Label lblNombre = new Label(pizza.getNombre());
        lblNombre.getStyleClass().add("tarjeta-nombre");

        Label lblPrecio = new Label(pizza.getPrecio() + " €");
        lblPrecio.getStyleClass().add("tarjeta-precio");

        Button btnComprar = new Button("Comprar");
        btnComprar.setOnAction(e -> comprar(pizza));

        if (pizza.getDescripcion() != null && !pizza.getDescripcion().isEmpty()) {
            Tooltip.install(tarjeta, new Tooltip(pizza.getDescripcion()));
        }

        tarjeta.getChildren().addAll(lblNombre, lblPrecio, btnComprar);

        return tarjeta;
    }

    private void comprar(PizzaEntity pizza) {

        try {
            UsuarioEntity cliente = usuarioDAO.consultarPorId(ControllerLogin.usuarioActual.getId());
            PizzaEntity pizzaActual = pizzaDAO.consultarPizzaPorId(pizza.getId());

            if (cliente == null || !cliente.isActivo()) {
                System.out.println("No puedes realizar pedidos con una cuenta inactiva.");
                return;
            }
            if (pizzaActual == null || !pizzaActual.isActiva()) {
                System.out.println("La pizza ya no está disponible.");
                return;
            }

            PedidoEntity pedido = new PedidoEntity(0, cliente.getId(), pizzaActual.getId(),
                    "", 1, pizzaActual.getPrecio(),
                    pizzaActual.getPrecio(), PedidoEntity.PENDIENTE);

            if (pedidoDAO.realizarPedido(pedido)) {
                System.out.println("Pedido realizado correctamente.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
