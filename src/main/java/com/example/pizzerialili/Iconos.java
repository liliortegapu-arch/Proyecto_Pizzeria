package com.example.pizzerialili;

import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class Iconos {

    public static FontIcon crear(FontAwesomeSolid icono, int tamano, Color color) {

        FontIcon fontIcon = new FontIcon(icono);
        fontIcon.setIconSize(tamano);
        fontIcon.setIconColor(color);

        return fontIcon;
    }
}
