package com.ejercicio.service;

import com.ejercicio.model.Libro;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class ImporterService {

    public List<Libro> reedFromCSV(String filePath) {

        List<Libro> libros = new ArrayList<>();
        try(InputStream inputStream=getClass().getClassLoader().getResourceAsStream("libros.csv");
            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream))){
            String linea;
            br.readLine();
            while ((linea=br.readLine())!=null){
                String[] datos=linea.split(";");
                Libro libro=new Libro();
                libro.setTitulo(datos[0]);
                libro.setAutor(datos[1]);
                libro.setGenero(datos[2]);
                libro.setAnio_publicacion(Integer.parseInt(datos[3]));
                libro.setDisponible(Boolean.parseBoolean(datos[4]));
                libros.add(libro);
            }

        }catch (Exception e){
            e.printStackTrace();
        }


        return null;
    }

}
