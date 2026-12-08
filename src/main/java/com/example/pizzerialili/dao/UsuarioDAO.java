package com.example.pizzerialili.dao;

import com.example.pizzerialili.bd.ConexionBD;
import com.example.pizzerialili.entity.TopClienteEntity;
import com.example.pizzerialili.entity.UsuarioEntity;

import java.sql.*;
import java.util.ArrayList;

public class UsuarioDAO {

    private ConexionBD conexionBD;

    public UsuarioDAO(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    // 1. REGISTRAR CLIENTE
    public boolean registrarCliente(UsuarioEntity usuario) throws SQLException {

        String sql = "insert into usuarios(nombre, usuario, email, password, tipo, activo) values (?,?,?,?,'cliente',true)";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, usuario.getNombre());
        ps.setString(2, usuario.getUsuario());
        ps.setString(3, usuario.getEmail());
        ps.setString(4, usuario.getPassword());

        int res = ps.executeUpdate();

        ps.close();
        con.close();

        return res > 0;
    }

    public UsuarioEntity consultarPorUsuario(String usuario) throws SQLException {

        String sql = "select * from usuarios where usuario = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, usuario);

        ResultSet rs = ps.executeQuery();

        UsuarioEntity ue = null;

        if (rs.next()) {
            ue = mapearUsuario(rs);
        }

        rs.close();
        ps.close();
        con.close();

        return ue;
    }

    public UsuarioEntity consultarPorId(int id) throws SQLException {

        String sql = "select * from usuarios where id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        UsuarioEntity ue = null;

        if (rs.next()) {
            ue = mapearUsuario(rs);
        }

        rs.close();
        ps.close();
        con.close();

        return ue;
    }

    // 4. LISTADO DE TODOS LOS CLIENTES
    public ArrayList<UsuarioEntity> listarClientes() throws SQLException {

        String sql = "select * from usuarios where tipo = 'cliente' order by nombre";

        ArrayList<UsuarioEntity> listaClientes = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            listaClientes.add(mapearUsuario(rs));
        }

        rs.close();
        ps.close();
        con.close();

        return listaClientes;
    }

    // 5. DAR DE BAJA A UN CLIENTE (no se borra, solo se desactiva)
    public boolean darDeBajaCliente(int id) throws SQLException {

        String sql = "update usuarios set activo = false where id = ? and tipo = 'cliente'";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int res = ps.executeUpdate();

        ps.close();
        con.close();

        return res > 0;
    }

    // 6. MODIFICAR USUARIO (perfil)
    public boolean modificarUsuario(UsuarioEntity usuario) throws SQLException {

        String sql = "update usuarios set nombre = ?, usuario = ?, email = ?, password = ? where id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, usuario.getNombre());
        ps.setString(2, usuario.getUsuario());
        ps.setString(3, usuario.getEmail());
        ps.setString(4, usuario.getPassword());
        ps.setInt(5, usuario.getId());

        int res = ps.executeUpdate();

        ps.close();
        con.close();

        return res > 0;
    }

    // 7. NUMERO DE CLIENTES ACTIVOS
    public int contarClientes() throws SQLException {

        String sql = "select count(*) from usuarios where tipo = 'cliente' and activo = true";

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

    // 8. TOP 5 CLIENTES QUE MAS PIZZAS HAN COMPRADO
    public ArrayList<TopClienteEntity> listarTopClientes() throws SQLException {

        String sql = "select u.nombre, sum(p.cantidad) as total "
                + "from pedidos p inner join usuarios u on p.id_usuario = u.id "
                + "group by u.id, u.nombre "
                + "order by total desc "
                + "limit 5";

        ArrayList<TopClienteEntity> listaTop = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        int posicion = 1;

        while (rs.next()) {
            TopClienteEntity te = new TopClienteEntity();

            te.setPosicion(posicion);
            te.setNombre(rs.getString("nombre"));
            te.setTotalPizzas(rs.getInt("total"));

            listaTop.add(te);
            posicion++;
        }

        rs.close();
        ps.close();
        con.close();

        return listaTop;
    }

    private UsuarioEntity mapearUsuario(ResultSet rs) throws SQLException {

        UsuarioEntity ue = new UsuarioEntity();

        ue.setId(rs.getInt("id"));
        ue.setNombre(rs.getString("nombre"));
        ue.setUsuario(rs.getString("usuario"));
        ue.setEmail(rs.getString("email"));
        ue.setPassword(rs.getString("password"));
        ue.setTipo(rs.getString("tipo"));
        ue.setActivo(rs.getBoolean("activo"));

        return ue;
    }
}
