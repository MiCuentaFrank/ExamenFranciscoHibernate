package com.ejercicio;

import com.ejercicio.dto.LibroDAO;
import com.ejercicio.dto.LibrosDAOImpl;
import com.ejercicio.model.Libro;
import com.ejercicio.service.ImporterService;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        guardarLibro();

    }

    public static void guardarLibro() {
        ImporterService importerService = new ImporterService();
        LibroDAO libroDAO = new LibrosDAOImpl();
        List<Libro> libros = importerService.reedFromCSV("libros.csv");
        libroDAO.insertarAll(libros);
        System.out.println("Se han guardado los libros");
    }
    public static void mostrarLibros(){
        LibroDAO libroDAO = new LibrosDAOImpl();
        List<Libro> libros = libroDAO.findAvailable();
        for (Libro l: libros) {
            System.out.println(l);
        }

    }
    public static void mostrarLibrosPorGenero(String genero){
        LibroDAO libroDAO = new LibrosDAOImpl();
        List<Libro> libros = libroDAO.findByGenero(genero);
        for (Libro l: libros) {
            System.out.println(l);
        }
    }
    public static void mostrarLibrosPorRangoDeAnios(Integer yearMin, Integer year
}