package com.example.pizzerialili;

import com.example.pizzerialili.entity.TopClienteEntity;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.UsuarioDAO;

public class ControllerTopClientes {
    private UsuarioDAO usuarioDAO = new UsuarioDAO(new ConexionBD());


    @FXML
    private TableView<TopClienteEntity> tabla;

    @FXML
    private TableColumn<TopClienteEntity, Integer> colPosicion;

    @FXML
    private TableColumn<TopClienteEntity, String> colNombre;

    @FXML
    private TableColumn<TopClienteEntity, Integer> colTotal;

    @FXML
    private void initialize() {

        colPosicion.setCellValueFactory(new PropertyValueFactory<>("posicion"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalPizzas"));

        try {
            tabla.setItems(FXCollections.observableArrayList(usuarioDAO.listarTopClientes()));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
