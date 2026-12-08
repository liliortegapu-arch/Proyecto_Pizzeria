package com.example.pizzerialili;

import javafx.scene.control.Label;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import javafx.scene.paint.Color;
import com.example.pizzerialili.Iconos;
import com.example.pizzerialili.entity.PedidoEntity;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.PedidoDAO;
import com.example.pizzerialili.dao.PizzaDAO;
import com.example.pizzerialili.dao.UsuarioDAO;

// Gestion de pedidos del propietario
public class ControllerPedidos {
    private PedidoDAO pedidoDAO = new PedidoDAO(new ConexionBD());


    @FXML
    private Button btnActualizar;


    @FXML
    private TableView<PedidoEntity> tabla;

    @FXML
    private TableColumn<PedidoEntity, String> colCliente;

    @FXML
    private TableColumn<PedidoEntity, String> colFecha;

    @FXML
    private TableColumn<PedidoEntity, String> colPizzas;

    @FXML
    private TableColumn<PedidoEntity, String> colImporte;

    @FXML
    private TableColumn<PedidoEntity, String> colEstado;

    @FXML
    private TableColumn<PedidoEntity, Void> colAcciones;

    @FXML
    private void initialize() {
        btnActualizar.setGraphic(Iconos.crear(FontAwesomeSolid.SYNC_ALT, 16, Color.WHITE));


        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaTexto"));
        colPizzas.setCellValueFactory(new PropertyValueFactory<>("detalle"));
        colImporte.setCellValueFactory(new PropertyValueFactory<>("importeTexto"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        // Columna Estado: un ComboBox con los tres estados
        colEstado.setCellFactory(col -> new TableCell<PedidoEntity, String>() {

            private final ComboBox<String> combo = new ComboBox<>(FXCollections.observableArrayList(PedidoEntity.ESTADOS));
            private boolean cargando = false;

            {
                combo.setOnAction(e -> {
                    if (cargando || getTableRow() == null || getTableRow().getItem() == null) {
                        return;
                    }
                    getTableRow().getItem().setEstado(combo.getValue());
                });
            }

            @Override
            protected void updateItem(String estado, boolean empty) {
                super.updateItem(estado, empty);

                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    cargando = true;
                    combo.setValue(getTableRow().getItem().getEstado());
                    cargando = false;
                    setGraphic(combo);
                }
            }
        });

        // Columna Acciones: boton para guardar el estado en la base de datos
        colAcciones.setCellFactory(col -> new TableCell<PedidoEntity, Void>() {

            private final Button btnGuardar = new Button("Guardar");

            {
                btnGuardar.setGraphic(Iconos.crear(FontAwesomeSolid.SAVE, 14, Color.WHITE));
                btnGuardar.setOnAction(e -> {
                    if (getTableRow() != null && getTableRow().getItem() != null) {
                        guardarEstado(getTableRow().getItem());
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnGuardar);
            }
        });

        cargarPedidos();
    }

    private void cargarPedidos() {

        try {
            tabla.setItems(FXCollections.observableArrayList(pedidoDAO.listarPedidos()));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void guardarEstado(PedidoEntity pedido) {

        try {
            if (pedido.getId() <= 0 || !java.util.Arrays.asList(PedidoEntity.ESTADOS).contains(pedido.getEstado())) {
                System.out.println("El estado no es válido.");
                return;
            }
            if (pedidoDAO.modificarEstado(pedido.getId(), pedido.getEstado())) {
                System.out.println("Estado del pedido actualizado.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void actualizar() {
        cargarPedidos();
    }
}
