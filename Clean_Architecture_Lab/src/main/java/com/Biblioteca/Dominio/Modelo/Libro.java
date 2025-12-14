
package com.Biblioteca.Dominio.Modelo;

public class Libro {

    // Atributos principales del libro
    private String isbn;
    private String titulo;
    private Autor autor;
    private boolean disponible;

    /**
     * Constructor del Libro
     * 
     * @param isbn   Código ISBN del libro
     * @param titulo Título del libro
     * @param autor  Autor del libro
     */
    public Libro(String isbn, String titulo, Autor autor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true; // Por defecto, el libro está disponible
    }

    // ===== Getters =====

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // ===== Comportamiento del dominio =====

    /**
     * Marca el libro como prestado (no disponible)
     */
    public void prestar() {
        this.disponible = false;
    }

    /**
     * Marca el libro como devuelto (disponible)
     */
    public void devolver() {
        this.disponible = true;
    }
}