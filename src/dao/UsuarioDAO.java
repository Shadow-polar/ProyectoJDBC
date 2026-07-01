/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.ResultSet;
import java.util.ArrayList;

public class UsuarioDAO {
    
    private Conexion conexion = new Conexion();
    
    public void insertar(Usuario usuario) {

    String sql = "INSERT INTO usuarios(nombre, correo) VALUES (?, ?)";

    try {

        Connection con = conexion.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, usuario.getNombre());
        ps.setString(2, usuario.getCorreo());

        ps.executeUpdate();

        System.out.println("Usuario registrado correctamente.");

        ps.close();
        con.close();

    } catch (SQLException e) {

        System.out.println("Error al registrar el usuario.");
        e.printStackTrace();

    }
    }
    public ArrayList<Usuario> listar() {

    ArrayList<Usuario> lista = new ArrayList<>();

    String sql = "SELECT * FROM usuarios";

    try {

        Connection con = conexion.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Usuario usuario = new Usuario();

            usuario.setId(rs.getInt("id"));
            usuario.setNombre(rs.getString("nombre"));
            usuario.setCorreo(rs.getString("correo"));

            lista.add(usuario);

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {

        System.out.println("Error al consultar usuarios.");
        e.printStackTrace();

    }

    return lista;

}
    
    public void actualizar(Usuario usuario) {

    String sql = "UPDATE usuarios SET nombre = ?, correo = ? WHERE id = ?";

    try {

        Connection con = conexion.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, usuario.getNombre());
        ps.setString(2, usuario.getCorreo());
        ps.setInt(3, usuario.getId());

        int filas = ps.executeUpdate();

        if (filas > 0) {
            System.out.println("Usuario actualizado correctamente.");
        } else {
            System.out.println("No se encontró un usuario con ese ID.");
        }

        ps.close();
        con.close();

    } catch (SQLException e) {

        System.out.println("Error al actualizar el usuario.");
        e.printStackTrace();

    }

}
    
    public void eliminar(int id) {

    String sql = "DELETE FROM usuarios WHERE id = ?";

    try {

        Connection con = conexion.conectar();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            System.out.println("Usuario eliminado correctamente.");
        } else {
            System.out.println("No existe un usuario con ese ID.");
        }

        ps.close();
        con.close();

    } catch (SQLException e) {

        System.out.println("Error al eliminar el usuario.");
        e.printStackTrace();

    }

}
    
}


