package org.example.personal;

public class Maquinista implements IMaquinista{
    private String nombreCompleto;
    private String dni;
    private int sueldoMensual;
    private String rango;

    public Maquinista(String nombreCompleto, String dni, int sueldoMensual, String rango) {
        this.nombreCompleto = nombreCompleto;
        this.dni = dni;
        this.sueldoMensual = sueldoMensual;
        this.rango = rango;
    }

    @Override
    public void conducir(){
        System.out.println("El maquinista " + nombreCompleto + ", " + rango + ", inicia la marcha del tren.");
    }

    @Override
    public void parar(){
        System.out.println("El maquinista " + nombreCompleto + ", " + rango + ", detiene la marcha del tren.");
    }
}
