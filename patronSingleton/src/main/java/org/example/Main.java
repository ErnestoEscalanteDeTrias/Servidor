package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Configurador configurador = Configurador.obtenerInstancia();

        configurador.setConfiguracion("Interfaz grande");

        System.out.println("Configuración actual: " + configurador.getConfiguracion());
    }
}
