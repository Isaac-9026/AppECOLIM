package com.example.appecolim.entidades;

public class Instalacion {
    private int idInstalacion;
    private String nombreInstalacion;

    public Instalacion(int id, String nombre){
        this.idInstalacion = id;
        this.nombreInstalacion = nombre;
    }

    public int getIdInstalacion() { return idInstalacion; }
    public String getNombreInstalacion() { return nombreInstalacion; }

    @Override
    public String toString() {
        return nombreInstalacion;  // <-- lo que se verá en el spinner
    }
}