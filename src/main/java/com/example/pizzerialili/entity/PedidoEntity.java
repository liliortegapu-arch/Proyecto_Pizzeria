package com.example.pizzerialili.entity;

public class PedidoEntity {

    public static final String PENDIENTE = "Pendiente";
    public static final String EN_PROCESO = "En proceso";
    public static final String A_RECOGER = "A recoger";
    public static final String[] ESTADOS = {PENDIENTE, EN_PROCESO, A_RECOGER};

    private int id;
    private int idUsuario;
    private int idPizza;
    private String fecha;
    private int cantidad;
    private double precio;
    private double importe;
    private String estado;

    // Datos extra que vienen de los JOIN (solo para mostrar en las tablas)
    private String nombreCliente;
    private String nombrePizza;

    public PedidoEntity() {
    }

    public PedidoEntity(int id, int idUsuario, int idPizza, String fecha, int cantidad, double precio, double importe, String estado) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.idPizza = idPizza;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.precio = precio;
        this.importe = importe;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdPizza() {
        return idPizza;
    }

    public void setIdPizza(int idPizza) {
        this.idPizza = idPizza;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNombrePizza() {
        return nombrePizza;
    }

    public void setNombrePizza(String nombrePizza) {
        this.nombrePizza = nombrePizza;
    }

    public String getDetalle() {
        return nombrePizza + " x" + cantidad;
    }
    public String getImporteTexto() {
        return importe + " €";
    }

}
