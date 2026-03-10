package com.example.appecolim.entidades;

public class Trabajador {
    private int idTrabajador;
    private String nombres;
    private String apellidos;

    public Trabajador(int id, String nombres, String apellidos){
        this.idTrabajador = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public int getIdTrabajador() { return idTrabajador; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }

    @Override
    public String toString() {
        return nombres + " " + apellidos;  // <-- lo que se verá en el spinner
    }
}