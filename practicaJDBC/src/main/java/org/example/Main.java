package org.example;

import org.example.dao.ExcusaDao;
import org.example.dao.ExcusaDaoImp;
import org.example.model.Excusa;

public class Main {
    public static void main(String[] args) {
        ExcusaDao dao = new ExcusaDaoImp();

        System.out.println("--1. Consulta Basica--");
        for (Excusa e : dao.consutaBasica()) {
            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa() + " | Dias Retraso: " + e.getDiasRetraso() + " | Nivel de drama: " + e.getNivelDrama());
        }

        System.out.println();
        System.out.println("--2. Consulta LikeBetween--");
        for (Excusa e : dao.consutaLikeBetween()){
            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa());
        }

        System.out.println();
        System.out.println("--3. Consulta IsNull--");
        for (Excusa e : dao.consutaIsNull()){
            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa());
        }
    }
}
