package com.devsenior.persistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.devsenior.Model.Libro;
import com.devsenior.Model.Prestamo;
import com.devsenior.Model.Usuario;

public class Repositorio {
    private List<Libro> libros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void agregarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public Optional<Usuario> buscarUsuario(int id) {
        /**
         * En Java, un Stream es una secuencia de elementos que puedes procesar de forma declarativa 
         * (similar a cómo trabajas con consultas en SQL o con funciones en otros lenguajes).
         * 
         * Un Stream NO es una estructura de datos nueva (no es una lista ni un array), sino una vista de los datos existentes.
         */
        return usuarios.stream().filter(u -> u.getId() == id).findFirst();
    }

    /**
     * Optional<T> es una clase contenedor genérica introducida en Java 8 que representa un valor que puede estar presente o ausente (nulo).
        En lugar de devolver null cuando no hay un resultado, un método puede devolver un Optional.
        Así, el programador se ve "forzado" a pensar en la posibilidad de ausencia del valor y manejarla de forma segura.
     */
    public Optional<Libro> buscarLibro(String isbn) {
        return libros.stream().filter(l -> l.getIsbn().equals(isbn)).findFirst();
    }
}
