package com.example.pizzerialili;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import javafx.scene.paint.Color;
import com.example.pizzerialili.Iconos;
import com.example.pizzerialili.entity.PizzaEntity;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.PizzaDAO;

public class ControllerPizzas {
    private PizzaDAO pizzaDAO = new PizzaDAO(new ConexionBD());


    @FXML
    private Button btnNuevaPizza, btnModificar, btnDarDeBaja;


    @FXML
    private TableView<PizzaEntity> tabla;

    @FXML
    private TableColumn<PizzaEntity, String> colNombre;

    @FXML
    private TableColumn<PizzaEntity, String> colPrecio;

    @FXML
    private TableColumn<PizzaEntity, String> colDisponibilidad;

    @FXML
    private void initialize() {
        btnNuevaPizza.setGraphic(Iconos.crear(FontAwesomeSolid.PLUS, 16, Color.WHITE));
        btnModificar.setGraphic(Iconos.crear(FontAwesomeSolid.EDIT, 16, Color.WHITE));
        btnDarDeBaja.setGraphic(Iconos.crear(FontAwesomeSolid.TRASH, 16, Color.WHITE));


        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioTexto"));
        colDisponibilidad.setCellValueFactory(new PropertyValueFactory<>("disponibilidad"));

        cargarPizzas();
    }

    private void cargarPizzas() {

        try {
            tabla.setItems(FXCollections.observableArrayList(pizzaDAO.listarPizzas()));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void nuevaPizza() {
        abrirFormulario(null);
    }

    @FXML
    private void modificarPizza() {

        PizzaEntity seleccionada = tabla.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            System.out.println("Selecciona una pizza de la tabla.");
            return;
        }

        abrirFormulario(seleccionada);
    }

    @FXML
    private void darDeBajaPizza() {

        PizzaEntity seleccionada = tabla.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            System.out.println("Selecciona una pizza de la tabla.");
            return;
        }

        if (!seleccionada.isActiva()) {
            System.out.println("Esa pizza ya está dada de baja.");
            return;
        }

        try {
            if (pizzaDAO.darDeBajaPizza(seleccionada.getId())) {
                cargarPizzas();
            } else {
                System.out.println("No se ha podido dar de baja la pizza.");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void abrirFormulario(PizzaEntity pizza) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/pizzerialili/pizza-formulario.fxml"));
            Parent root = loader.load();

            ControllerPizzaFormulario controlador = loader.getController();
            controlador.setPizza(pizza);

            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/estilo/estilos.css").toExternalForm());

            Stage dialogo = new Stage();
            dialogo.initModality(Modality.APPLICATION_MODAL);
            dialogo.initOwner(tabla.getScene().getWindow());
            dialogo.setTitle(pizza == null ? "Nueva pizza" : "Modificar pizza");
            dialogo.setScene(scene);
            dialogo.setResizable(false);
            dialogo.showAndWait();

            if (controlador.isGuardado()) {
                cargarPizzas();
            }

        } catch (IOException e) {
            System.out.println("No se ha podido abrir el formulario.\n" + e.getMessage());
        }
    }
}
