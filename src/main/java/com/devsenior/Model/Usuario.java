package com.devsenior.Model;

public class Usuario {
    private static Integer contadorId = 0;
    private Integer id;
    private String nombre;
    private TipoUsuario tipoUsuario;

    public Usuario(String nombre, TipoUsuario tipoUsuario){
        this.nombre = nombre;
        this.tipoUsuario = tipoUsuario;
        this.id  = ++contadorId;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    @Override
    public String toString() {
        return String.format("""
            Id: %d
            Nombre: %s
            Tipo Usuario: %s
            """, id, nombre, tipoUsuario);
    }
}
