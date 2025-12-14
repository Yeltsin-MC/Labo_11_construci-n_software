package com.Biblioteca.Aplicacion.CasosdeUso;

import com.Biblioteca.Aplicacion.dto.LibroPreguntaDTO;
import com.Biblioteca.Aplicacion.dto.LibroRespuestaDTO;
import com.Biblioteca.Dominio.Modelo.Autor;
import com.Biblioteca.Dominio.Modelo.Libro;
import com.Biblioteca.Dominio.Repositorio.RepositorioLibro;

/**
 * Caso de Uso: Añadir Libro
 * 
 * Coordina la lógica para crear y guardar un libro.
 */
public class AñadirLibroCU {

    private final RepositorioLibro repositorioLibro;

    /**
     * El repositorio se inyecta desde afuera (infraestructura)
     */
    public AñadirLibroCU(RepositorioLibro repositorioLibro) {
        this.repositorioLibro = repositorioLibro;
    }

    /**
     * Ejecuta el caso de uso
     */
    public LibroRespuestaDTO ejecutar(LibroPreguntaDTO dto) {

        Autor autor = new Autor(dto.nombreAutor, dto.nacionalidadAutor);
        Libro libro = new Libro(dto.isbn, dto.titulo, autor);

        repositorioLibro.guardar(libro);

        return new LibroRespuestaDTO(
                "Libro agregado correctamente: " + libro.getTitulo()
        );
    }
}