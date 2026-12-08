package com.example.pizzerialili.dao;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.entity.PizzaEntity;

import java.sql.*;
import java.util.ArrayList;

public class PizzaDAO {

    private ConexionBD conexionBD;

    public PizzaDAO(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    // 1. ALTA PIZZA
    public boolean darDeAltaPizza(PizzaEntity pizza) throws SQLException {

        String sql = "insert into pizzas(nombre, descripcion, precio, imagen, activa) values (?,?,?,?,true)";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, pizza.getNombre());
        ps.setString(2, pizza.getDescripcion());
        ps.setDouble(3, pizza.getPrecio());
        ps.setString(4, pizza.getImagen());

        int res = ps.executeUpdate();

        ps.close();
        con.close();

        return res > 0;
    }

    // 2. MODIFICAR PIZZA
    public boolean modificarPizza(PizzaEntity pizza) throws SQLException {

        String sql = "update pizzas set nombre = ?, descripcion = ?, precio = ?, imagen = ?, activa = ? where id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, pizza.getNombre());
        ps.setString(2, pizza.getDescripcion());
        ps.setDouble(3, pizza.getPrecio());
        ps.setString(4, pizza.getImagen());
        ps.setBoolean(5, pizza.isActiva());
        ps.setInt(6, pizza.getId());

        int res = ps.executeUpdate();

        ps.close();
        con.close();

        return res > 0;
    }

    public boolean darDeBajaPizza(int id) throws SQLException {

        String sql = "update pizzas set activa = false where id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int res = ps.executeUpdate();

        ps.close();
        con.close();

        return res > 0;
    }

    public PizzaEntity consultarPizzaPorId(int id) throws SQLException {

        String sql = "select * from pizzas where id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        PizzaEntity pe = null;

        if (rs.next()) {
            pe = mapearPizza(rs);
        }

        rs.close();
        ps.close();
        con.close();

        return pe;
    }

    // 5. LISTADO DE TODAS LAS PIZZAS (propietario)
    public ArrayList<PizzaEntity> listarPizzas() throws SQLException {
        return listar("select * from pizzas order by nombre");
    }

    // 6. LISTADO DE PIZZAS DISPONIBLES (carta del cliente)
    public ArrayList<PizzaEntity> listarPizzasActivas() throws SQLException {
        return listar("select * from pizzas where activa = true order by nombre");
    }

    // 7. NUMERO DE PIZZAS DISPONIBLES
    public int contarPizzasActivas() throws SQLException {

        String sql = "select count(*) from pizzas where activa = true";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        int total = 0;

        if (rs.next()) {
            total = rs.getInt(1);
        }

        rs.close();
        ps.close();
        con.close();

        return total;
    }

    private ArrayList<PizzaEntity> listar(String sql) throws SQLException {

        ArrayList<PizzaEntity> listaPizzas = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            listaPizzas.add(mapearPizza(rs));
        }

        rs.close();
        ps.close();
        con.close();

        return listaPizzas;
    }

    private PizzaEntity mapearPizza(ResultSet rs) throws SQLException {

        PizzaEntity pe = new PizzaEntity();

        pe.setId(rs.getInt("id"));
        pe.setNombre(rs.getString("nombre"));
        pe.setDescripcion(rs.getString("descripcion"));
        pe.setPrecio(rs.getDouble("precio"));
        pe.setImagen(rs.getString("imagen"));
        pe.setActiva(rs.getBoolean("activa"));

        return pe;
    }
}
