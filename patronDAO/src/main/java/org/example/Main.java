package org.example;

import org.example.dao.LibroDao;
import org.example.dao.LibroDaoImp;
import org.example.model.Libro;

import java.util.List;
import java.util.NoSuchElementException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        LibroDao libroDao = new LibroDaoImp();

        List<Libro> listaLibros = libroDao.obtenerTodos();

        System.out.println("Todos los libros:");
        for (Libro libro : listaLibros){
            System.out.println(libro.getId() + " - " + libro);
        }

        try {
            Libro libro1 = libroDao.obtenerPorId(1);

            System.out.println("\nLibro con ID " + libro1.getId() + ":");
            System.out.println(libro1.getId() + " - " + libro1);

            Libro libro2 = libroDao.obtenerPorId(50);

            System.out.println("\nLibro con ID " + libro2.getId() + ":");
            System.out.println(libro2.getId() + " - " + libro2);

        }catch (NoSuchElementException nsee){
            System.out.println("\nError: " + nsee.getMessage());
        }

        try {
            System.out.println("\nActualizando libro con ID 1...");
            Libro libro1 = libroDao.obtenerPorId(1);

            libro1.setAnioPublicacion(1969);
            libroDao.actualizar(libro1);
            System.out.println("Libro actualizado con éxito.");

            System.out.println("\nActualizando libro con ID 50...");
            Libro libro2 = libroDao.obtenerPorId(50);

            libro2.setAnioPublicacion(1969);
            libroDao.actualizar(libro2);
            System.out.println("Libro actualizado con éxito.");

        }catch (NoSuchElementException nsee){
            System.out.println("\nError: " + nsee.getMessage());
        }catch (IllegalArgumentException iae){
            System.out.println("\nError: " + iae.getMessage());
        }

        System.out.println("\nTodos los libros despues de actualizar:");
        for (Libro libro : listaLibros){
            System.out.println(libro.getId() + " - " + libro);
        }

        try {
            System.out.println("\nEliminando libro con ID 1...");
            libroDao.eliminar(1);
            System.out.println("Libro eliminado con éxito.");


            System.out.println("\nEliminando libro con ID 50...");
            libroDao.eliminar(50);
            System.out.println("Libro eliminado con éxito.");

        }catch (NoSuchElementException nsee){
            System.out.println("\nError: " + nsee.getMessage());
        }

        System.out.println("\nTodos los libros despues de eliminar:");
        for (Libro libro : listaLibros){
            System.out.println(libro.getId() + " - " + libro);
        }

        try {
            Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1969);

            System.out.println("\nAgregando \"" + libro1.getTitulo() + "\"...");
            libroDao.agregar(libro1);
            System.out.println("Agregado con éxito.");

            Libro libro2 = null;

            System.out.println("\nAgregando un libro...");
            libroDao.agregar(libro2);
            System.out.println("Agregado con éxito.");

        }catch (IllegalArgumentException iae){
            System.out.println("\nError: " + iae.getMessage());
        }

        System.out.println("\nTodos los libros despues de agregar de nuevo al eliminado:");
        for (Libro libro : listaLibros){
            System.out.println(libro.getId() + " - " + libro);
        }
    }
}
