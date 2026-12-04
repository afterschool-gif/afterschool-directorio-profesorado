/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package majotech.directorioprofesorado.modelo;

/**
 *
 * @author maria
 */
public class Profesor {
        // Atributos: uno por cada columna de la tabla profesor (privados = encapsulamiento)
    private String idProfesor;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private String materia;
    private String especialidad;
    private String publico;
    private String idiomas;
    private String estado;

    public Profesor() {
    }

    public Profesor(String idProfesor, String nombre, String apellido, String telefono, String correo, String materia, String especialidad, String publico, String idiomas, String estado) {
        this.idProfesor = idProfesor;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.materia = materia;
        this.especialidad = especialidad;
        this.publico = publico;
        this.idiomas = idiomas;
        this.estado = estado;
    }

    public String getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(String idProfesor) {
        this.idProfesor = idProfesor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getPublico() {
        return publico;
    }

    public void setPublico(String publico) {
        this.publico = publico;
    }

    public String getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(String idiomas) {
        this.idiomas = idiomas;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Profesor{" + "idProfesor=" + idProfesor + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono=" + telefono + ", correo=" + correo + ", materia=" + materia + ", especialidad=" + especialidad + ", publico=" + publico + ", idiomas=" + idiomas + ", estado=" + estado + '}';
    }
    
}
