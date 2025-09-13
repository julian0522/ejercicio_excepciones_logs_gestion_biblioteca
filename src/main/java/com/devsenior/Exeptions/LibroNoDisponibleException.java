package com.devsenior.Exeptions;

public class LibroNoDisponibleException extends Exception{
    public LibroNoDisponibleException(String mensaje){
        super(mensaje);
    }

    public LibroNoDisponibleException(String mensaje, Throwable causa){
        super(mensaje, causa);
    }
}
