package com.example.pizzerialili.entity;

public class TopClienteEntity {

    private int posicion;
    private String nombre;
    private int totalPizzas;

    public TopClienteEntity() {
    }

    public TopClienteEntity(int posicion, String nombre, int totalPizzas) {
        this.posicion = posicion;
        this.nombre = nombre;
        this.totalPizzas = totalPizzas;
    }

    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTotalPizzas() {
        return totalPizzas;
    }

    public void setTotalPizzas(int totalPizzas) {
        this.totalPizzas = totalPizzas;
    }
}
