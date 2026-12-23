package org.example;

import org.example.maquinaria.Locomotora;
import org.example.maquinaria.Tren;
import org.example.personal.*;

public class Main {
    static void main() {

        IMaquinista maquinista = new Maquinista("Paco Porras", "56834288K", 2400, "Capitan");
        IMecanico mecanico = new Mecanico("Alfredo Gutierrez", 601767233, Mecanico.Especialidad.FRENOS);
        JefeEstacion jefeEstacion = new JefeEstacion("Pedro Perez", "87237745F");

        Locomotora locomotora = new Locomotora("91 71 0002 520-1 E-RF", 2010, 7510, mecanico);
        Tren tren = new Tren(locomotora, maquinista);

        try {
            tren.engancharVagon(10000, 8000, "Guisantes");
            tren.engancharVagon(10000, 7500, "Judias");
            tren.engancharVagon(10000, 9000, "Pañales");
            tren.engancharVagon(10000, 10000, "Tomates");
            tren.engancharVagon(10000, 10000, "Pimientos");
            tren.engancharVagon(10000, 10000, "Langostinos");
            tren.engancharVagon(10000, 18000, "Patatas");
        }catch (IllegalArgumentException iae){
            System.out.println(iae.getMessage() + "No se pudo unir al tren.");
        }

        locomotora.iniciarMantenimiento();

        tren.iniciarMarcha();

        locomotora.finalizarMantenimiento();

        tren.iniciarMarcha();

        locomotora.iniciarMantenimiento();

        tren.detenerMarcha();
    }
}
