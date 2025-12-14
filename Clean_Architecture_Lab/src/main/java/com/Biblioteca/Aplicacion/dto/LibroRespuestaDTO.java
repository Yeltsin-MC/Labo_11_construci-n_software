
package com.Biblioteca.Aplicacion.dto;

/**
 * DTO de salida luego de añadir un libro.
 */
public class LibroRespuestaDTO {

    public String mensaje;

    public LibroRespuestaDTO(String mensaje) {
        this.mensaje = mensaje;
    }
}