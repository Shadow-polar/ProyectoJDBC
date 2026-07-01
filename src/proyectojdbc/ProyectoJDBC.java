/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectojdbc;

import conexion.Conexion;
import dao.UsuarioDAO;
import modelo.Usuario;
/**
 *
 * @author Pc
 */
public class ProyectoJDBC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

    /**
    Conexion conexion = new Conexion();

    conexion.conectar();
    */
    
    /**
    Usuario usuario = new Usuario();

    usuario.setNombre("Diego Moreno");
    usuario.setCorreo("diego@gmail.com");

    UsuarioDAO dao = new UsuarioDAO();

    dao.insertar(usuario);
    */
    
    /**
    UsuarioDAO dao = new UsuarioDAO();

    for (Usuario usuario : dao.listar()) {

    System.out.println("----------------------");
    System.out.println("ID: " + usuario.getId());
    System.out.println("Nombre: " + usuario.getNombre());
    System.out.println("Correo: " + usuario.getCorreo());
    */
    
    /**
    UsuarioDAO dao = new UsuarioDAO();

    Usuario usuario = new Usuario();

    usuario.setId(1);
    usuario.setNombre("Juan Pérez Actualizado");
    usuario.setCorreo("juan.actualizado@gmail.com");

    dao.actualizar(usuario);
    */
    
    
    UsuarioDAO dao = new UsuarioDAO();

    dao.eliminar(1);
    
}
    
}
    

