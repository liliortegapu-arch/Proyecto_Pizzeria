package com.example.pizzerialili;

import javafx.scene.image.Image;

import java.io.InputStream;

public class Imagenes {

    public static Image cargar(String ruta) {
        if (ruta == null || ruta.isEmpty()) {
            return null;
        }

        InputStream imagen = Imagenes.class.getResourceAsStream(ruta);

        if (imagen == null) {
            return null;
        }

        return new Image(imagen);
    }
}
