package org.example;

public class Configurador {

    private static Configurador instancia;

    private String configuracion;

    private Configurador() {
        this.configuracion = "Por defecto";
    }

    public static Configurador obtenerInstancia(){
        if (instancia == null){
            instancia = new Configurador();
        }
        return instancia;
    }

    public String getConfiguracion() {
        return configuracion;
    }

    public void setConfiguracion(String configuracion) {
        this.configuracion = configuracion;
    }
}
