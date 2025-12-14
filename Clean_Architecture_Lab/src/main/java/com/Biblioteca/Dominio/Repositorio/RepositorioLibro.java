package com.Biblioteca.Dominio.Repositorio;

import java.util.List;
import com.Biblioteca.Dominio.Modelo.Libro;

/**
 * Contrato del repositorio de libros
 */
public interface RepositorioLibro {

    void guardar(Libro libro);

    List<Libro> listar();
}
