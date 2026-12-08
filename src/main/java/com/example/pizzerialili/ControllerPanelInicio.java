package com.example.pizzerialili;

import javafx.scene.control.Button;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import javafx.scene.paint.Color;
import com.example.pizzerialili.Iconos;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.PedidoDAO;
import com.example.pizzerialili.dao.PizzaDAO;
import com.example.pizzerialili.dao.UsuarioDAO;

public class ControllerPanelInicio {
    private UsuarioDAO usuarioDAO = new UsuarioDAO(new ConexionBD());
    private PizzaDAO pizzaDAO = new PizzaDAO(new ConexionBD());
    private PedidoDAO pedidoDAO = new PedidoDAO(new ConexionBD());


    @FXML
    private Label iconoPizzas, iconoClientes, iconoPedidos, iconoDinero;


    @FXML
    private Label lblPizzas;

    @FXML
    private Label lblClientes;

    @FXML
    private Label lblPedidos;

    @FXML
    private Label lblDinero;

    @FXML
    private void initialize() {
        iconoPizzas.setGraphic(Iconos.crear(FontAwesomeSolid.PIZZA_SLICE, 34, Color.web("#800000")));
        iconoClientes.setGraphic(Iconos.crear(FontAwesomeSolid.USERS, 34, Color.web("#800000")));
        iconoPedidos.setGraphic(Iconos.crear(FontAwesomeSolid.SHOPPING_CART, 34, Color.web("#800000")));
        iconoDinero.setGraphic(Iconos.crear(FontAwesomeSolid.COINS, 34, Color.web("#800000")));


        try {
            lblPizzas.setText(String.valueOf(pizzaDAO.contarPizzasActivas()));
            lblClientes.setText(String.valueOf(usuarioDAO.contarClientes()));
            lblPedidos.setText(String.valueOf(pedidoDAO.contarPedidos()));
            lblDinero.setText(pedidoDAO.sumarImportes() + " €");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
