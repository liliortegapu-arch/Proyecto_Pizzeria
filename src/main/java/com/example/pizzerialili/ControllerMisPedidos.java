package com.example.pizzerialili;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import javafx.scene.paint.Color;
import com.example.pizzerialili.Iconos;
import com.example.pizzerialili.entity.PedidoEntity;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.PedidoDAO;
import com.example.pizzerialili.dao.PizzaDAO;
import com.example.pizzerialili.dao.UsuarioDAO;

public class ControllerMisPedidos {
    private PedidoDAO pedidoDAO = new PedidoDAO(new ConexionBD());


    @FXML
    private Button btnActualizar;


    @FXML
    private TableView<PedidoEntity> tabla;

    @FXML
    private TableColumn<PedidoEntity, String> colFecha;

    @FXML
    private TableColumn<PedidoEntity, String> colPizza;

    @FXML
    private TableColumn<PedidoEntity, String> colPrecio;

    @FXML
    private TableColumn<PedidoEntity, String> colEstado;

    @FXML
    private void initialize() {
        btnActualizar.setGraphic(Iconos.crear(FontAwesomeSolid.SYNC_ALT, 16, Color.WHITE));


        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaTexto"));
        colPizza.setCellValueFactory(new PropertyValueFactory<>("nombrePizza"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("importeTexto"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        cargarPedidos();
    }

    private void cargarPedidos() {

        try {
            tabla.setItems(FXCollections.observableArrayList(
                    pedidoDAO.listarPedidosPorUsuario(ControllerLogin.usuarioActual.getId())));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Vuelve a consultar la base de datos para ver los cambios del propietario
    @FXML
    private void actualizar() {
        cargarPedidos();
    }
}
