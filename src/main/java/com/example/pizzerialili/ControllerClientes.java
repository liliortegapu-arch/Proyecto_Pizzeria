package com.example.pizzerialili;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import javafx.scene.paint.Color;
import com.example.pizzerialili.Iconos;
import com.example.pizzerialili.entity.UsuarioEntity;
import javafx.collections.FXCollections;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.UsuarioDAO;

public class ControllerClientes {
    private UsuarioDAO usuarioDAO = new UsuarioDAO(new ConexionBD());


    @FXML
    private Button btnDarDeBaja;


    @FXML
    private TextField txtBuscar;

    @FXML
    private TableView<UsuarioEntity> tabla;

    @FXML
    private TableColumn<UsuarioEntity, String> colNombre;

    @FXML
    private TableColumn<UsuarioEntity, String> colUsuario;

    @FXML
    private TableColumn<UsuarioEntity, String> colEmail;

    @FXML
    private TableColumn<UsuarioEntity, String> colEstado;

    private ArrayList<UsuarioEntity> clientes = new ArrayList<>();

    @FXML
    private void initialize() {
        btnDarDeBaja.setGraphic(Iconos.crear(FontAwesomeSolid.TRASH, 16, Color.WHITE));


        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        cargarClientes();

        txtBuscar.textProperty().addListener((obs, anterior, texto) -> {
            buscarClientes(texto);
        });
    }

    private void cargarClientes() {

        try {
            clientes = usuarioDAO.listarClientes();
            tabla.setItems(FXCollections.observableArrayList(clientes));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void buscarClientes(String texto) {
        ArrayList<UsuarioEntity> encontrados = new ArrayList<>();
        String buscar = texto.toLowerCase();

        for (UsuarioEntity cliente : clientes) {
            if (cliente.getNombre().toLowerCase().contains(buscar)
                    || cliente.getUsuario().toLowerCase().contains(buscar)
                    || cliente.getEmail().toLowerCase().contains(buscar)) {
                encontrados.add(cliente);
            }
        }

        tabla.setItems(FXCollections.observableArrayList(encontrados));
    }

    @FXML
    private void darDeBajaCliente() {

        UsuarioEntity seleccionado = tabla.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            System.out.println("Selecciona un cliente de la tabla.");
            return;
        }

        if (!seleccionado.isActivo()) {
            System.out.println("Ese cliente ya está dado de baja.");
            return;
        }

        try {
            if (usuarioDAO.darDeBajaCliente(seleccionado.getId())) {
                cargarClientes();
            } else {
                System.out.println("No se ha podido dar de baja al cliente.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
