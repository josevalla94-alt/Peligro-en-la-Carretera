package com.unah.clases;

public class RegistroPuntaje {

    private String nombre;
    private int puntos;

    public RegistroPuntaje(String nombre, int puntos) {
        this.nombre = nombre;
        this.puntos = puntos;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }
}