package org.example.dao;

import org.example.model.Libro;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class LibroDaoImp implements LibroDao{

    private List<Libro> listaLibros = new ArrayList<>();

    public LibroDaoImp() {
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967);
        listaLibros.add(libro1);
        Libro libro2 = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605);
        listaLibros.add(libro2);
    }

    @Override
    public List<Libro> obtenerTodos() {
        return listaLibros;
    }

    @Override
    public Libro obtenerPorId(int id) {

        for(Libro libro : listaLibros){
            if(libro.getId() == id){
                return libro;
            }
        }
        throw new NoSuchElementException("No existe ningún libro cuyo ID sea " + id + ".");
    }

    @Override
    public void agregar(Libro libro) {
        if (libro == null){
            throw new IllegalArgumentException("No puede pasar un libro vacio.");
        }

        listaLibros.add(libro);
    }

    @Override
    public void actualizar(Libro libroActualizado) {

        if (libroActualizado == null){
            throw new IllegalArgumentException("No puede pasar un libro vacio.");
        }

        Libro libro = obtenerPorId(libroActualizado.getId());

        libro.setTitulo(libroActualizado.getTitulo());
        libro.setAutor(libroActualizado.getAutor());
        libro.setAnioPublicacion(libroActualizado.getAnioPublicacion());
    }

    @Override
    public void eliminar(int id) {

        Libro libroEliminado = obtenerPorId(id);
        listaLibros.remove(libroEliminado);
    }
}
