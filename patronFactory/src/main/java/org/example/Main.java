package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        ElementoAndaluzFactory factory = new AndaluciaFactory();

        List<String> tipos = new ArrayList<>();
        tipos.add("Flamenco");
        tipos.add("Gazpacho");
        tipos.add("Feria de Sevilla");
        tipos.add(null);
        tipos.add("");
        tipos.add("Hola");

        for (String tipo : tipos){
            try {
              ElementoAndaluz elementoAndaluz = factory.createElementoAndaluz(tipo);
              elementoAndaluz.describir();
          }catch (NullPointerException | IllegalArgumentException npe){
              System.out.println(npe.getMessage());
          }
        }



//        try {
//            ElementoAndaluz flamenco = factory.createElementoAndaluz("Flamenco");
//            flamenco.describir();
//        }catch (NullPointerException | IllegalArgumentException npe){
//            System.out.println(npe.getMessage());
//        }
//        try {
//            ElementoAndaluz gazpacho = factory.createElementoAndaluz("Gazpacho");
//            gazpacho.describir();
//        }catch (NullPointerException | IllegalArgumentException npe){
//            System.out.println(npe.getMessage());
//        }
//        try {
//            ElementoAndaluz feriaDeAril = factory.createElementoAndaluz("Feria de Abril");
//            feriaDeAril.describir();
//        }catch (NullPointerException | IllegalArgumentException npe){
//            System.out.println(npe.getMessage());
//        }
//        try {
//            ElementoAndaluz mal1 = factory.createElementoAndaluz(null);
//            mal1.describir();
//        }catch (NullPointerException | IllegalArgumentException npe){
//            System.out.println(npe.getMessage());
//        }
//        try {
//            ElementoAndaluz mal2 = factory.createElementoAndaluz("");
//            mal2.describir();
//        }catch (NullPointerException | IllegalArgumentException npe){
//            System.out.println(npe.getMessage());
//        }
//        try {
//            ElementoAndaluz mal3 = factory.createElementoAndaluz("Hola");
//            mal3.describir();
//        }catch (NullPointerException | IllegalArgumentException npe){
//            System.out.println(npe.getMessage());
//        }
    }
}
