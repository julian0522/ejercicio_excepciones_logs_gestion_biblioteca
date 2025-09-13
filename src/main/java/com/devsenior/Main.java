package com.devsenior;

import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.devsenior.Model.Libro;
import com.devsenior.Model.TipoUsuario;
import com.devsenior.Model.Usuario;
import com.devsenior.Services.BibliotecaService;
import com.devsenior.persistence.Repositorio;

public class Main {
    private static Repositorio repo = new Repositorio();
    private static BibliotecaService service = new BibliotecaService(repo);
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        // Datos iniciales
        repo.agregarUsuario(new Usuario("Ana", TipoUsuario.ESTUDIANTE));
        repo.agregarLibro(new Libro("El Quijote", "Cervantes", "ISBN001"));
        repo.agregarLibro(new Libro("Cien Años de Soledad", "García Márquez", "ISBN002"));

        logger.info("Inicio de la aplicacion");

        try (Scanner sc = new Scanner(System.in)) {
            boolean salir = false;
            while (!salir) {
                System.out.println("\n--- Biblioteca ---");
                System.out.println("1. Listar libros disponibles");
                System.out.println("2. Prestar libro");
                System.out.println("3. Devolver libro");
                System.out.println("0. Salir");
                System.out.print("Opción: ");
                int opcion = sc.nextInt();

                switch (opcion) {
                    case 1 -> service.listarLibrosDisponibles().forEach(System.out::println);
                    case 2 -> {
                        System.out.print("ID usuario: ");
                        int uid = sc.nextInt();
                        System.out.print("ISBN libro: ");
                        String isbn = sc.next();
                        service.prestarLibro(uid, isbn);
                    }
                    case 3 -> {
                        System.out.print("ID usuario: ");
                        int uid = sc.nextInt();
                        System.out.print("ISBN libro: ");
                        String isbn = sc.next();
                        service.devolverLibro(uid, isbn);
                    }
                    case 4 -> {
                        repo.getPrestamos().forEach(System.out::println);
                        repo.getUsuarios().forEach(System.out::println);
                    }
                    case 0 -> {
                        System.out.println("Saliendo...");
                        salir = true;
                    }
                    default -> System.out.println("Opción no válida.");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            logger.error(e.getMessage());
        }
    }
}