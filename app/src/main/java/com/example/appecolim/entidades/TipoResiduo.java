package com.example.appecolim.entidades;

public class TipoResiduo {
    private int idResiduo;
    private String nombreResiduo;

    public TipoResiduo(int id, String nombre){
        this.idResiduo = id;
        this.nombreResiduo = nombre;
    }

    public int getIdResiduo() { return idResiduo; }
    public String getNombreResiduo() { return nombreResiduo; }

    @Override
    public String toString() {
        return nombreResiduo;  // <-- lo que se verá en el spinner
    }
}