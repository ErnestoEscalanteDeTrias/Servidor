package org.example;

import org.example.dao.ExcusaDao;
import org.example.dao.ExcusaDaoImp;
import org.example.model.Excusa;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExcusaDao dao = new ExcusaDaoImp();
        Scanner teclado = new Scanner(System.in);
        int opcion = -1;

        while (opcion!=0){
            try {
                System.out.println("\n-------CONSULTAS-------");
                System.out.println("1. Consulta Básica");
                System.out.println("2. Consulta LikeBetween");
                System.out.println("3. Consulta IsNull");
                System.out.println("4. Consulta Avanzada");
                System.out.println("0. SALIR");
                System.out.println("-----------------------");

                System.out.print("Elija una opción: ");
                opcion = teclado.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.println("\n--1. Consulta Básica--");
                        for (Excusa e : dao.consultantBasic()) {
                            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa() + " | Días Retraso: " + e.getDiasRetraso() + " | Nivel de drama: " + e.getNivelDrama());
                        }
                        break;
                    case 2:
                        System.out.println("\n--2. Consulta LikeBetween--");
                        for (Excusa e : dao.consultantLikeBetween()) {
                            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa() + " | Días de retraso: " + e.getDiasRetraso());
                        }
                        break;
                    case 3:
                        System.out.println("\n--3. Consulta IsNull--");
                        for (Excusa e : dao.consultantIsNull()) {
                            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa() + " | Credibilidad: " + e.getCredibidildad() + " | Nivel de drama: " + e.getNivelDrama());
                        }
                        break;
                    case 4:
                        System.out.println("\n--4. Consulta Avanzada--");
                        for (Excusa e : dao.consultantAvanzada()) {
                            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa() + " | Credibilidad: " + e.getCredibidildad() + " | Nivel de drama: " + e.getNivelDrama() + " | Días de retraso: " + e.getDiasRetraso());
                        }
                        break;
                    case 0:
                        System.out.println("\nCerrando consultas.");
                        break;
                    default:
                        System.out.println("\nElija una opción válida");
                        break;
                }
            }catch (InputMismatchException ime){
                System.out.println("\nEl valor introducido debe ser un numero.");
                teclado.nextLine();
            }
        }
        
        
//        System.out.println("--1. Consulta Básica--");
//        for (Excusa e : dao.consutaBasica()) {
//            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa() + " | Dias Retraso: " + e.getDiasRetraso() + " | Nivel de drama: " + e.getNivelDrama());
//        }
//
//        System.out.println();
//        System.out.println("--2. Consulta LikeBetween--");
//        for (Excusa e : dao.consutaLikeBetween()){
//            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa() + " | Días de retraso: " + e.getDiasRetraso());
//        }
//
//        System.out.println();
//        System.out.println("--3. Consulta IsNull--");
//        for (Excusa e : dao.consutaIsNull()){
//            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa() + " | Credibilidad: " + e.getCredibidildad() + " | Nivel de drama: " + e.getNivelDrama());
//        }
//
//        System.out.println();
//        System.out.println("--4. Consulta Avanzada--");
//        for (Excusa e : dao.consutaAvanzada()){
//            System.out.println("Nombre: " + e.getNombre() + " | Excusa: " + e.getExcusa() + " | Credibilidad: " + e.getCredibidildad() + " | Nivel de drama: " + e.getNivelDrama() + " | Días de retraso: " + e.getDiasRetraso());
//        }
    }
}
