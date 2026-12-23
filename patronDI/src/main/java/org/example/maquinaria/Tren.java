package org.example.maquinaria;

import org.example.personal.IMaquinista;

import java.util.ArrayList;
import java.util.List;

public class Tren {
    private static final int MAX_VAGONES = 5;

    private Locomotora locomotora;
    private List<Vagon> vagones;
    private IMaquinista maquinista;

    public Tren(Locomotora locomotora, IMaquinista maquinista) {
        this.locomotora = locomotora;
        this.vagones = new ArrayList<>();
        this.maquinista = maquinista;
    }

    public void engancharVagon(double cargaMaxima, double cargaActual, String mercancia){
        if (vagones.size() >= MAX_VAGONES){
            System.out.println("Se ha alcanzado el maximo de vagones que puede llevar una locomotora");
        }else {
            vagones.add(new Vagon(cargaMaxima, cargaActual, mercancia));
            System.out.println("Vagón unido correctamente");
        }
    }

    public void iniciarMarcha(){
        maquinista.conducir();
        locomotora.arrancar();
    }

    public void detenerMarcha(){
        maquinista.parar();
        locomotora.detener();
    }
}
