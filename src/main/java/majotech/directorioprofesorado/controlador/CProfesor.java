package majotech.directorioprofesorado.controlador;

import majotech.directorioprofesorado.modelo.Profesor;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Controlador del profesorado: aquí está el CRUD contra la tabla profesor.
 */
public class CProfesor {

    // C del CRUD: guarda un profe nuevo en la tabla profesor
    public static void registrarProfesor(Profesor p) {
        String sql = "INSERT INTO profesor (id_profesor, nombre, apellido, telefono, correo, materia, "
                + "especialidad, publico, idiomas, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = Conexion.getConnect().prepareStatement(sql)) {
            ps.setString(1, p.getIdProfesor());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getApellido());
            ps.setString(4, p.getTelefono());
            ps.setString(5, p.getCorreo().isEmpty() ? null : p.getCorreo()); // correo opcional
            ps.setString(6, p.getMateria());
            ps.setString(7, p.getEspecialidad());
            ps.setString(8, p.getPublico());
            ps.setString(9, p.getIdiomas());
            ps.setString(10, p.getEstado());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro guardado: " + p.getNombre() + " " + p.getApellido());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar: " + e.getMessage());
        }
    }

    // R del CRUD: muestra todo el profesorado en la tabla
    public static void buscarProfesores(DefaultTableModel modelo) {
        llenarTabla("SELECT * FROM profesor ORDER BY apellido, nombre", null, modelo);
    }

    // R del CRUD: muestra solo a la persona con ese documento
    public static void buscarProfesor(String documento, DefaultTableModel modelo) {
        llenarTabla("SELECT * FROM profesor WHERE id_profesor = ?", documento, modelo);
        if (modelo.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "No hay ningún registro con el documento " + documento);
        }
    }

    // Ejecuta la consulta y pinta cada fila del resultado en la tabla
    private static void llenarTabla(String sql, String documento, DefaultTableModel modelo) {
        modelo.setRowCount(0); // vacía la tabla antes de llenarla
        try (PreparedStatement ps = Conexion.getConnect().prepareStatement(sql)) {
            if (documento != null) {
                ps.setString(1, documento);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) { // mientras haya filas en el resultado
                    Object[] fila = {
                        rs.getString("id_profesor"), rs.getString("nombre"), rs.getString("apellido"),
                        rs.getString("telefono"), rs.getString("correo"), rs.getString("materia"),
                        rs.getString("especialidad"), rs.getString("publico"), rs.getString("idiomas"),
                        rs.getString("estado")
                    };
                    modelo.addRow(fila);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al consultar: " + e.getMessage());
        }
    }

    // U del CRUD: actualiza los datos de un profe. El documento no se cambia: es la llave primaria
    public static void modificarProfesor(Profesor p) {
        String sql = "UPDATE profesor SET nombre = ?, apellido = ?, telefono = ?, correo = ?, materia = ?, "
                + "especialidad = ?, publico = ?, idiomas = ?, estado = ? WHERE id_profesor = ?";
        try (PreparedStatement ps = Conexion.getConnect().prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getCorreo().isEmpty() ? null : p.getCorreo());
            ps.setString(5, p.getMateria());
            ps.setString(6, p.getEspecialidad());
            ps.setString(7, p.getPublico());
            ps.setString(8, p.getIdiomas());
            ps.setString(9, p.getEstado());
            ps.setString(10, p.getIdProfesor()); // el WHERE: SOLO esta persona
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Datos actualizados: " + p.getNombre() + " " + p.getApellido());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
        }
    }

    // D del CRUD: elimina a una persona. También lleva WHERE: sin él se borraría TODA la tabla
    public static void eliminarProfesor(String documento) {
        String sql = "DELETE FROM profesor WHERE id_profesor = ?";
        try (PreparedStatement ps = Conexion.getConnect().prepareStatement(sql)) {
            ps.setString(1, documento);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro eliminado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }
}