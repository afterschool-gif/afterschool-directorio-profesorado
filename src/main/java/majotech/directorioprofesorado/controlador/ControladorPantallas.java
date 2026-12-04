/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package majotech.directorioprofesorado.controlador;

import majotech.directorioprofesorado.vista.VProfesor;

/**
 *
 * @author maria
 */
public class ControladorPantallas {
        // Guarda la ventana del profesorado para poder abrirla y cerrarla desde cualquier parte
    private static VProfesor pantallaProfesor;

    // Abre la ventana del directorio de profesorado, centrada en la pantalla
    public static void abrirPantallaProfesor() {
        pantallaProfesor = new VProfesor();
        pantallaProfesor.setLocationRelativeTo(null);
        pantallaProfesor.setVisible(true);
    }

    // Cierra la ventana y libera la memoria
    public static void cerrarPantallaProfesor() {
        if (pantallaProfesor != null) {
            pantallaProfesor.dispose();
            pantallaProfesor = null;
        }
    }
    
}
