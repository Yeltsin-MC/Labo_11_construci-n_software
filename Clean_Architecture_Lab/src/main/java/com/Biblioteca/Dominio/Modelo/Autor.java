
package com.Biblioteca.Dominio.Modelo;

public class Autor {

    // Atributos del autor
    private String nombre;
    private String nacionalidad;

    /**
     * Constructor del Autor
     * 
     * @param nombre        Nombre del autor
     * @param nacionalidad Nacionalidad del autor
     */
    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    // ===== Getters =====

    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }
}