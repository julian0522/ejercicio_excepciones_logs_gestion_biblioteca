package com.devsenior.Services;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.devsenior.Exeptions.LibroNoDisponibleException;
import com.devsenior.Exeptions.MaximoPrestamosExceptions;
import com.devsenior.Exeptions.UsuarioNoEncontradoException;
import com.devsenior.Model.Libro;
import com.devsenior.Model.Prestamo;
import com.devsenior.Model.Usuario;
import com.devsenior.persistence.Repositorio;

public class BibliotecaService {
    private Repositorio repositorio;
    private static final Logger logger = LogManager.getLogger(BibliotecaService.class);

    public BibliotecaService(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void prestarLibro(int usuarioId, String isbn)
            throws UsuarioNoEncontradoException, LibroNoDisponibleException, MaximoPrestamosExceptions {

        Usuario usuario = repositorio.buscarUsuario(usuarioId)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado: " + usuarioId));

        Libro libro = repositorio.buscarLibro(isbn)
                .orElseThrow(() -> new LibroNoDisponibleException("Libro no encontrado: " + isbn));

        if (!libro.estaDisponible()) {
            logger.warn("Intento de prestar libro no disponible: " + libro.getTitulo());
            throw new LibroNoDisponibleException("El libro ya está prestado.");
        }

        long prestamosActivos = repositorio.getPrestamos().stream()
                .filter(p -> p.getUsuario().getId() == usuarioId && p.getFechaDevolucion() == null)
                .count();

        if (prestamosActivos >= 3) {
            logger.warn("Usuario " + usuario.getNombre() + " superó el máximo de préstamos.");
            throw new MaximoPrestamosExceptions("El usuario alcanzó el máximo de préstamos permitidos.");
        }

        Prestamo prestamo = new Prestamo(usuario, libro);
        libro.setDisponible(false);
        repositorio.agregarPrestamo(prestamo);

        logger.info("Prestado libro '" + libro.getTitulo() + "' a " + usuario.getNombre());
    }

    public void devolverLibro(int usuarioId, String isbn) throws Exception {
        Prestamo prestamo = repositorio.getPrestamos().stream()
                .filter(p -> p.getUsuario().getId() == usuarioId &&
                        p.getLibro().getIsbn().equals(isbn) &&
                        p.getFechaDevolucion() == null)
                .findFirst()
                .orElseThrow(() -> new Exception("No existe un préstamo activo con esos datos."));

        prestamo.devolver();
        logger.info("Libro devuelto: " + prestamo.getLibro().getTitulo() + " por " + prestamo.getUsuario().getNombre());
    }

    public List<Libro> listarLibrosDisponibles() {
        return repositorio.getLibros().stream().filter(l -> l.estaDisponible() == true).toList();
    }
}
