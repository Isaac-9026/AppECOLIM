package com.example.appecolim.entidades;

public class Registro {

    private int idRegistro;
    private String fecha;
    private double cantidad;
    private String area;
    private String observaciones;
    private int idTrabajador;
    private int idInstalacion;
    private int idResiduo;

    private String nombreTrabajador;
    private String nombreInstalacion;
    private String nombreResiduo;

    public Registro() {
    }

    // Constructor para registrar
    public Registro(String fecha, double cantidad, String area, String observaciones,
                    int idTrabajador, int idInstalacion, int idResiduo) {
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.area = area;
        this.observaciones = observaciones;
        this.idTrabajador = idTrabajador;
        this.idInstalacion = idInstalacion;
        this.idResiduo = idResiduo;
    }

    // Constructor para actualizar o eliminar
    public Registro(int idRegistro, String fecha, double cantidad, String area, String observaciones,
                    int idTrabajador, int idInstalacion, int idResiduo) {
        this.idRegistro = idRegistro;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.area = area;
        this.observaciones = observaciones;
        this.idTrabajador = idTrabajador;
        this.idInstalacion = idInstalacion;
        this.idResiduo = idResiduo;
    }

    // GETTERS Y SETTERS
    // Agregar getters y setters
    public String getNombreTrabajador() { return nombreTrabajador; }
    public void setNombreTrabajador(String nombreTrabajador) { this.nombreTrabajador = nombreTrabajador; }

    public String getNombreInstalacion() { return nombreInstalacion; }
    public void setNombreInstalacion(String nombreInstalacion) { this.nombreInstalacion = nombreInstalacion; }

    public String getNombreResiduo() { return nombreResiduo; }
    public void setNombreResiduo(String nombreResiduo) { this.nombreResiduo = nombreResiduo; }
    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public int getIdTrabajador() {
        return idTrabajador;
    }

    public void setIdTrabajador(int idTrabajador) {
        this.idTrabajador = idTrabajador;
    }

    public int getIdInstalacion() {
        return idInstalacion;
    }

    public void setIdInstalacion(int idInstalacion) {
        this.idInstalacion = idInstalacion;
    }

    public int getIdResiduo() {
        return idResiduo;
    }

    public void setIdResiduo(int idResiduo) {
        this.idResiduo = idResiduo;
    }
}