package org.iesalandalus.programacion.javafx.entidades;

public class Personaje {
    private String nombre;
    private int edad;

    public Personaje(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return String.format("Nombre: %s Edad: %d", nombre, edad);
    }
}
