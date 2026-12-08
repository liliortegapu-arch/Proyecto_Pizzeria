package com.example.pizzerialili.dao;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.entity.PedidoEntity;

import java.sql.*;
import java.util.ArrayList;

public class PedidoDAO {

    private ConexionBD conexionBD;

    public PedidoDAO(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    // 1. REALIZAR PEDIDO
    public boolean realizarPedido(PedidoEntity pedido) throws SQLException {

        String sql = "insert into pedidos(id_usuario, id_pizza, fecha, cantidad, precio, importe, estado) values (?,?,NOW(),?,?,?,?)";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, pedido.getIdUsuario());
        ps.setInt(2, pedido.getIdPizza());
        ps.setInt(3, pedido.getCantidad());
        ps.setDouble(4, pedido.getPrecio());
        ps.setDouble(5, pedido.getImporte());
        ps.setString(6, pedido.getEstado());

        int res = ps.executeUpdate();

        ps.close();
        con.close();

        return res > 0;
    }

    // 2. LISTADO DE TODOS LOS PEDIDOS (propietario)
    public ArrayList<PedidoEntity> listarPedidos() throws SQLException {

        String sql = "select p.*, u.nombre as cliente, z.nombre as pizza "
                + "from pedidos p "
                + "inner join usuarios u on p.id_usuario = u.id "
                + "inner join pizzas z on p.id_pizza = z.id "
                + "order by p.fecha desc";

        ArrayList<PedidoEntity> listaPedidos = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            listaPedidos.add(mapearPedido(rs));
        }

        rs.close();
        ps.close();
        con.close();

        return listaPedidos;
    }

    // 3. LISTADO DE PEDIDOS DE UN CLIENTE
    public ArrayList<PedidoEntity> listarPedidosPorUsuario(int idUsuario) throws SQLException {

        String sql = "select p.*, u.nombre as cliente, z.nombre as pizza "
                + "from pedidos p "
                + "inner join usuarios u on p.id_usuario = u.id "
                + "inner join pizzas z on p.id_pizza = z.id "
                + "where p.id_usuario = ? "
                + "order by p.fecha desc";

        ArrayList<PedidoEntity> listaPedidos = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, idUsuario);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            listaPedidos.add(mapearPedido(rs));
        }

        rs.close();
        ps.close();
        con.close();

        return listaPedidos;
    }

    // 4. MODIFICAR ESTADO
    public boolean modificarEstado(int id, String estado) throws SQLException {

        String sql = "update pedidos set estado = ? where id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, estado);
        ps.setInt(2, id);

        int res = ps.executeUpdate();

        ps.close();
        con.close();

        return res > 0;
    }

    // 5. NUMERO DE PEDIDOS
    public int contarPedidos() throws SQLException {

        String sql = "select count(*) from pedidos";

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

    // 6. DINERO TOTAL DE LOS PEDIDOS
    public double sumarImportes() throws SQLException {

        String sql = "select coalesce(sum(importe), 0) from pedidos";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        double total = 0;

        if (rs.next()) {
            total = rs.getDouble(1);
        }

        rs.close();
        ps.close();
        con.close();

        return total;
    }

    private PedidoEntity mapearPedido(ResultSet rs) throws SQLException {

        PedidoEntity pe = new PedidoEntity();

        pe.setId(rs.getInt("id"));
        pe.setIdUsuario(rs.getInt("id_usuario"));
        pe.setIdPizza(rs.getInt("id_pizza"));
        pe.setFecha(rs.getString("fecha"));
        pe.setCantidad(rs.getInt("cantidad"));
        pe.setPrecio(rs.getDouble("precio"));
        pe.setImporte(rs.getDouble("importe"));
        pe.setEstado(rs.getString("estado"));
        pe.setNombreCliente(rs.getString("cliente"));
        pe.setNombrePizza(rs.getString("pizza"));

        return pe;
    }
}
