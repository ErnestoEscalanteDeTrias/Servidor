package org.example.maquinaria;

import org.example.personal.IMecanico;

public class Locomotora {
    private String matricula;
    private int potencia;
    private int anioFabricacion;
    private IMecanico mecanico;
    private boolean enMarcha;
    private boolean enMantenimiento;

    public Locomotora(String matricula, int anioFabricacion, int potencia, IMecanico mecanico) {
        this.matricula = matricula;
        this.anioFabricacion = anioFabricacion;
        this.potencia = potencia;
        this.mecanico = mecanico;
        this.enMarcha = false;
        this.enMantenimiento = false;
    }

    public void arrancar(){
        if (enMantenimiento){
            System.out.println("No se pudo iniciar la marcha ya que se encuentra en mantenimiento actualmente por el mecanico " + mecanico.getNombreCompleto());
        }
        this.enMarcha = true;
    }

    public void detener(){
        this.enMarcha = false;
    }

    public void iniciarMantenimiento(){
        System.out.println("La locomotora con matricula (" + matricula + ") necesita un mantenimiento.");
        if (enMarcha){
            System.out.println("No se pudo iniciar el mantenimiento ya que la locomotora actualmente se encuentra en marcha.");
        }else {
            mecanico.realizarMantenimiento();
            this.enMantenimiento = true;
        }
    }
    public void finalizarMantenimiento(){
        mecanico.terminarMantenimiento();
        this.enMantenimiento = false;
    }
}
