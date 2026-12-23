package org.example.maquinaria;

class Vagon {
    private double cargaMaxima;
    private double cargaActual;
    private String mercancia;

    Vagon(double cargaMaxima, double cargaActual, String mercancia) {
        if (cargaActual > cargaMaxima){
            throw new IllegalArgumentException("Error de sobrecarga. ");
        }

        this.cargaMaxima = cargaMaxima;
        this.cargaActual = cargaActual;
        this.mercancia = mercancia;
    }
}
