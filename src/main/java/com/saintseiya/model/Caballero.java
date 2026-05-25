package com.saintseiya.model;

public class Caballero {
    private int id;
    private String nombre;
    private String constelacion;
    private String rango;
    private String cosmos;
    private int nivelPoder;
    private int armaduraId;

    public Caballero() {
    }

    public Caballero(int id, String nombre, String constelacion, String rango, String cosmos, int nivelPoder, int armaduraId) {
        this.id = id;
        this.nombre = nombre;
        this.constelacion = constelacion;
        this.rango = rango;
        this.cosmos = cosmos;
        this.nivelPoder = nivelPoder;
        this.armaduraId = armaduraId;
    }

    public Caballero(String nombre, String constelacion, String rango, String cosmos, int nivelPoder, int armaduraId) {
        this.nombre = nombre;
        this.constelacion = constelacion;
        this.rango = rango;
        this.cosmos = cosmos;
        this.nivelPoder = nivelPoder;
        this.armaduraId = armaduraId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getConstelacion() {
        return constelacion;
    }

    public void setConstelacion(String constelacion) {
        this.constelacion = constelacion;
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }

    public String getCosmos() {
        return cosmos;
    }

    public void setCosmos(String cosmos) {
        this.cosmos = cosmos;
    }

    public int getNivelPoder() {
        return nivelPoder;
    }

    public void setNivelPoder(int nivelPoder) {
        this.nivelPoder = nivelPoder;
    }

    public int getArmaduraId() {
        return armaduraId;
    }

    public void setArmaduraId(int armaduraId) {
        this.armaduraId = armaduraId;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s - %s - %s - cosmos=%s - poder=%d - armaduraId=%d", id, nombre, constelacion, rango, cosmos, nivelPoder, armaduraId);
    }
}
