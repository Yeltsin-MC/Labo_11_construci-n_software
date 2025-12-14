package com.Biblioteca.Infraestructura.Web;

import java.util.List;
import java.util.Scanner;

import com.Biblioteca.Aplicacion.CasosdeUso.AñadirLibroCU;
import com.Biblioteca.Aplicacion.CasosdeUso.ListarLibrosCU;
import com.Biblioteca.Aplicacion.dto.LibroPreguntaDTO;
import com.Biblioteca.Dominio.Modelo.Libro;

/**
 * Controlador que simula entradas externas por consola.
 */
public class ControladorLibro {

    private final AñadirLibroCU añadirLibroCU;
    private final ListarLibrosCU listarLibrosCU;

    public ControladorLibro(AñadirLibroCU añadirLibroCU, ListarLibrosCU listarLibrosCU) {
        this.añadirLibroCU = añadirLibroCU;
        this.listarLibrosCU = listarLibrosCU;
    }

    public void iniciar() {

        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== MENU BIBLIOTECA ===");
            System.out.println("1. Agregar libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    agregarLibroPorConsola(scanner);
                    break;

                case 2:
                    listarLibros();
                    break;

                case 3:
                    continuar = false;
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        }

        scanner.close();
    }

    private void agregarLibroPorConsola(Scanner scanner) {

        LibroPreguntaDTO dto = new LibroPreguntaDTO();

        System.out.print("ISBN: ");
        dto.isbn = scanner.nextLine();

        System.out.print("Titulo: ");
        dto.titulo = scanner.nextLine();

        System.out.print("Nombre del autor: ");
        dto.nombreAutor = scanner.nextLine();

        System.out.print("Nacionalidad del autor: ");
        dto.nacionalidadAutor = scanner.nextLine();

        añadirLibroCU.ejecutar(dto);
    }

    private void listarLibros() {

        List<Libro> libros = listarLibrosCU.ejecutar();

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        System.out.println("\n--- LISTA DE LIBROS ---");
        for (Libro libro : libros) {
            System.out.println(
                "ISBN: " + libro.getIsbn() +
                " | Titulo: " + libro.getTitulo() +
                " | Autor: " + libro.getAutor().getNombre()
            );
        }
    }
}
