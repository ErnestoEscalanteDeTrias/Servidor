package org.example;

import java.util.Locale;

public class AndaluciaFactory extends ElementoAndaluzFactory{
    @Override
    public ElementoAndaluz createElementoAndaluz(String tipo) {
        if (tipo == null){
            throw new NullPointerException("Error: Se ha enviado un tipo null");
        }

        switch (tipo.toLowerCase()){
            case "flamenco":
                return new Flamenco();
            case "gazpacho":
                return new Gazpacho();
            case "feria de abril":
                return new FeriaDeAbril();
            default:
                throw new IllegalArgumentException("Error: El elemento andaluz introducido no está registrado o no existe");
        }
    }
}
