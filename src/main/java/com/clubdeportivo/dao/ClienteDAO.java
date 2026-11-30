package com.clubdeportivo.dao;

import com.clubdeportivo.conexion.ConexionDB;
import com.clubdeportivo.modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// Clase para consultar la tabla clientes
public class ClienteDAO {

    // Trae todos los clientes
    public ArrayList<Cliente> listarTodos() throws SQLException {
        ArrayList<Cliente> lista = new ArrayList<>();
        Connection con = ConexionDB.conectar();
        String sql = "SELECT * FROM clientes ORDER BY nombre";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            lista.add(new Cliente(
                    rs.getInt("idcliente"),
                    rs.getString("nombre"),
                    rs.getString("telefono"),
                    rs.getBoolean("socio")
            ));
        }
        rs.close();
        ps.close();
        con.close();
        return lista;
    }
}
