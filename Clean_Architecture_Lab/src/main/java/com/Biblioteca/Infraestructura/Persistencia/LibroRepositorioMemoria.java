package com.Biblioteca.Infraestructura.Persistencia;

import java.util.ArrayList;
import java.util.List;

import com.Biblioteca.Dominio.Modelo.Libro;
import com.Biblioteca.Dominio.Repositorio.RepositorioLibro;

/**
 * Implementación en memoria del repositorio de libros.
 */
public class LibroRepositorioMemoria implements RepositorioLibro {

    private List<Libro> libros = new ArrayList<>();

    @Override
    public void guardar(Libro libro) {
        libros.add(libro);
        System.out.println("Repositorio: Libro guardado en memoria.");
    }

    /**
     * Devuelve todos los libros almacenados
     */
    public List<Libro> listar() {
        return libros;
    }
}
