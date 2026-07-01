/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Pc
 */
public class Conexion {
    
    private final String URL = "jdbc:mysql://localhost:3306/proyecto_jdbc";
    private final String USER = "root";
    private final String PASSWORD = "";
    
    
    public Connection conectar(){

    try{

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection conexion = DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );

        System.out.println("Conexión exitosa.");

        return conexion;

    }catch(ClassNotFoundException e){

        System.out.println("No se encontró el Driver JDBC.");
        e.printStackTrace();

    }catch(SQLException e){

        System.out.println("Error al conectar con la base de datos.");
        e.printStackTrace();

    }

    return null;

}
}
