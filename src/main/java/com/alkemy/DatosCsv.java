package com.alkemy;

public class DatosCsv {
    private int idTest;
    private String nombreTest;
    private String estado;
    private double tiempoEjecucion;

    public DatosCsv(int idTest, String nombreTest, String estado, double tiempoEjecucion) {
        this.idTest = idTest;
        this.nombreTest = nombreTest;
        this.estado = estado;
        this.tiempoEjecucion = tiempoEjecucion;
    }

    @Override
    public String toString() {
        return "DatosCsv{" +
                "idTest=" + idTest +
                ", nombreTest='" + nombreTest + '\'' +
                ", estado='" + estado + '\'' +
                ", tiempoEjecucion=" + tiempoEjecucion +
                '}';
    }

    public int getIdTest() {
        return idTest;
    }

    public void setIdTest(int idTest) {
        this.idTest = idTest;
    }

    public String getNombreTest() {
        return nombreTest;
    }

    public void setNombreTest(String nombreTest) {
        this.nombreTest = nombreTest;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getTiempoEjecucion() {
        return tiempoEjecucion;
    }

    public void setTiempoEjecucuion(double tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }
}
