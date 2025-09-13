package com.devsenior.Model;

import java.time.LocalDate;

public class Prestamo {
    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(Usuario usuario, Libro libro){
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void devolver(){
        this.fechaDevolucion = LocalDate.now();
        libro.setDisponible(true);
    }

     @Override
    public String toString() {
        return "Prestamo de " + libro.getTitulo() + " a " + usuario.getNombre() +
               " el " + fechaPrestamo + (fechaDevolucion == null ? "" : " (devuelto el " + fechaDevolucion + ")");
    }
}
