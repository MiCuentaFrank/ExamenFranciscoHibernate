package com.ejercicio.dto;

import com.ejercicio.model.Libro;

import java.util.List;

public interface LibroDAO {

    void insertarAll(List<Libro> libros);
    List<Libro>findByGenero(String genero);
    List<Libro>findByYearRange(Integer yearMin, Integer yearMax);
    List<Libro>findAvailable();

}
