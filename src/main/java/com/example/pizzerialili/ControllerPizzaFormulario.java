package com.example.pizzerialili;

import com.example.pizzerialili.entity.PizzaEntity;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.sql.SQLException;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.dao.PizzaDAO;

public class ControllerPizzaFormulario {
    private PizzaDAO pizzaDAO = new PizzaDAO(new ConexionBD());


    @FXML
    private Label lblTitulo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtDescripcion;

    @FXML
    private TextField txtPrecio;

    @FXML
    private ChoiceBox<String> cmbImagen;

    @FXML
    private ImageView imgPizza;

    @FXML
    private CheckBox chkDisponible;

    private PizzaEntity pizza;
    private String rutaImagen;
    private boolean guardado = false;

    public boolean isGuardado() {
        return guardado;
    }

    @FXML
    private void initialize() {
        cmbImagen.getItems().add("Pizza 1");
        cmbImagen.getItems().add("Pizza 2");
        cmbImagen.getItems().add("Pizza 3");
        cmbImagen.setValue("Pizza 1");
        imgPizza.setImage(Imagenes.cargar("/Imagen/pizzas/pizza1.png"));

        cmbImagen.setOnAction(e -> {
            if (cmbImagen.getValue().equals("Pizza 2")) {
                imgPizza.setImage(Imagenes.cargar("/Imagen/pizzas/pizza2.png"));
            } else if (cmbImagen.getValue().equals("Pizza 3")) {
                imgPizza.setImage(Imagenes.cargar("/Imagen/pizzas/pizza3.png"));
            } else {
                imgPizza.setImage(Imagenes.cargar("/Imagen/pizzas/pizza1.png"));
            }
        });
    }

    public void setPizza(PizzaEntity pizza) {

        this.pizza = pizza;

        if (pizza == null) {
            lblTitulo.setText("Nueva pizza");
            chkDisponible.setVisible(false);
            chkDisponible.setManaged(false);
        } else {
            lblTitulo.setText("Modificar pizza");
            txtNombre.setText(pizza.getNombre());
            txtDescripcion.setText(pizza.getDescripcion());
            txtPrecio.setText(String.valueOf(pizza.getPrecio()));
            chkDisponible.setSelected(pizza.isActiva());
            rutaImagen = pizza.getImagen();
            if ("/Imagen/pizzas/pizza2.png".equals(rutaImagen)) {
                cmbImagen.setValue("Pizza 2");
            } else if ("/Imagen/pizzas/pizza3.png".equals(rutaImagen)) {
                cmbImagen.setValue("Pizza 3");
            } else {
                cmbImagen.setValue("Pizza 1");
            }
            imgPizza.setImage(Imagenes.cargar(rutaImagen));
        }
    }

    @FXML
    private void guardar() {

        if (cmbImagen.getValue().equals("Pizza 2")) {
            rutaImagen = "/Imagen/pizzas/pizza2.png";
        } else if (cmbImagen.getValue().equals("Pizza 3")) {
            rutaImagen = "/Imagen/pizzas/pizza3.png";
        } else {
            rutaImagen = "/Imagen/pizzas/pizza1.png";
        }
        double precio;

        try {
            precio = Double.parseDouble(txtPrecio.getText().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            System.out.println("El precio debe ser un número, por ejemplo 9.50");
            return;
        }

        try {
            boolean res;

            if (pizza == null) {
                if (txtNombre.getText().trim().isEmpty() || txtDescripcion.getText().trim().isEmpty() || precio <= 0) {
                    System.out.println("Revisa los datos de la pizza.");
                    return;
                }
                PizzaEntity nueva = new PizzaEntity(0, txtNombre.getText().trim(), txtDescripcion.getText().trim(), precio, rutaImagen, true);
                res = pizzaDAO.darDeAltaPizza(nueva);
            } else {
                if (txtNombre.getText().trim().isEmpty() || txtDescripcion.getText().trim().isEmpty() || precio <= 0) {
                    System.out.println("Revisa los datos de la pizza.");
                    return;
                }
                PizzaEntity modificada = new PizzaEntity(pizza.getId(), txtNombre.getText().trim(),
                        txtDescripcion.getText().trim(), precio, rutaImagen, chkDisponible.isSelected());
                res = pizzaDAO.modificarPizza(modificada);
            }

            if (res) {
                guardado = true;
                cerrar();
            } else {
                System.out.println("No se han podido guardar los datos.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void cancelar() {
        cerrar();
    }

    private void cerrar() {
        ((Stage) txtNombre.getScene().getWindow()).close();
    }
}
