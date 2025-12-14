package com.Biblioteca;

import com.Biblioteca.Aplicacion.CasosdeUso.AñadirLibroCU;
import com.Biblioteca.Aplicacion.CasosdeUso.ListarLibrosCU;
import com.Biblioteca.Dominio.Repositorio.RepositorioLibro;
import com.Biblioteca.Infraestructura.Persistencia.LibroRepositorioMemoria;
import com.Biblioteca.Infraestructura.Web.ControladorLibro;

/**
 * Punto de entrada de la aplicación.
 */
public class MainBiblioteca {

    public static void main(String[] args) {

        // Repositorio (infraestructura)
        RepositorioLibro repositorio = new LibroRepositorioMemoria();

        // Casos de uso
        AñadirLibroCU añadirLibroCU = new AñadirLibroCU(repositorio);
        ListarLibrosCU listarLibrosCU = new ListarLibrosCU(repositorio);

        // Controlador
        ControladorLibro controlador =
                new ControladorLibro(añadirLibroCU, listarLibrosCU);

        // Inicio de la aplicación
        controlador.iniciar();
    }
}

