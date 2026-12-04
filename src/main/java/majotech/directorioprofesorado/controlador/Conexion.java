/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package majotech.directorioprofesorado.controlador;

/**
 *
 * @author maria
 */
public class Conexion {
        // La conexión abierta con MySQL, compartida por todo el programa
    private static java.sql.Connection connect;

    // Lee db.properties y abre la conexión; avisa si funcionó o no
    public static void conectar() {
        try {
            java.util.Properties datos = new java.util.Properties();
            datos.load(new java.io.FileInputStream("db.properties"));
            connect = java.sql.DriverManager.getConnection(
                    datos.getProperty("url"),
                    datos.getProperty("usuario"),
                    datos.getProperty("contrasena"));
            javax.swing.JOptionPane.showMessageDialog(null, "Conexión exitosa con afterschool_db");
        } catch (java.io.IOException | java.sql.SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Falló la conexión a la base de datos: " + e.getMessage());
        }
    }

    // Entrega la conexión a quien la necesite (el CRUD)
    public static java.sql.Connection getConnect() {
        return connect;
    }
}
