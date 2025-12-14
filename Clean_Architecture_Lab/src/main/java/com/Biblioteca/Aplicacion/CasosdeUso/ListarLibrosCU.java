package com.Biblioteca.Aplicacion.CasosdeUso;

import java.util.List;

import com.Biblioteca.Dominio.Modelo.Libro;
import com.Biblioteca.Dominio.Repositorio.RepositorioLibro;

/**
 * Caso de Uso: Listar Libros
 */
public class ListarLibrosCU {

    private final RepositorioLibro repositorioLibro;

    public ListarLibrosCU(RepositorioLibro repositorioLibro) {
        this.repositorioLibro = repositorioLibro;
    }

    public List<Libro> ejecutar() {
        return repositorioLibro.listar();
    }
}
