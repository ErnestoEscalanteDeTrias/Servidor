package org.example.personal;

public class Mecanico implements IMecanico{
    public enum Especialidad {FRENOS, HIDRAULICA}

    private String nombreCompleto;
    private int telefono;
    private Especialidad especialidad;

    public Mecanico(String nombreCompleto, int telefono, Especialidad especialidad) {
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.especialidad = especialidad;
    }

    @Override
    public void realizarMantenimiento() {
        System.out.println("El mecanico " + nombreCompleto + " inicia el mantenimiento de " + especialidad + " de la locomotora.");
    }

    @Override
    public void terminarMantenimiento(){
        System.out.println("El mecanico " + nombreCompleto + " termina el mantenimiento de " + especialidad + " de la locomotora.");
    }

    @Override
    public String getNombreCompleto() {
        return nombreCompleto;
    }
}
