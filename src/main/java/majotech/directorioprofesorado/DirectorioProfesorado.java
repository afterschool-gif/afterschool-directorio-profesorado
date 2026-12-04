/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package majotech.directorioprofesorado;

import majotech.directorioprofesorado.controlador.Conexion;
import majotech.directorioprofesorado.controlador.ControladorPantallas;

/**
 *
 * @author maria
 */
public class DirectorioProfesorado {

    public static void main(String[] args) {
                Conexion.conectar();
    ControladorPantallas.abrirPantallaProfesor();
    }
}
