package org.example.model;

import java.util.Date;

public class Excusa {
    private int id;
    private String nombre;
    private String curso;
    private String excusa;
    private int diasRetraso;
    private int credibidildad;
    private Date fechaEntrega;
    private Boolean aprobado;
    private int nivelDrama;

    public Excusa(int id, String nombre, String curso, String excusa, int diasRetraso, int credibidildad, Date fechaEntrega, Boolean aprobado, int nivelDrama) {
        this.id = id;
        this.nombre = nombre;
        this.curso = curso;
        this.credibidildad = credibidildad;
        this.diasRetraso = diasRetraso;
        this.excusa = excusa;
        this.fechaEntrega = fechaEntrega;
        this.aprobado = aprobado;
        this.nivelDrama = nivelDrama;
    }

    public Excusa(String nombre, String escusa, int diasRetraso, int nivelDrama) {
        this.nombre = nombre;
        this.excusa = escusa;
        this.diasRetraso = diasRetraso;
        this.nivelDrama = nivelDrama;
    }

    public int getId() {
        return id;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getExcusa() {
        return excusa;
    }

    public void setExcusa(String excusa) {
        this.excusa = excusa;
    }

    public int getDiasRetraso() {
        return diasRetraso;
    }

    public void setDiasRetraso(int diasRetraso) {
        this.diasRetraso = diasRetraso;
    }

    public Date getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(Date fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public int getCredibidildad() {
        return credibidildad;
    }

    public void setCredibidildad(int credibidildad) {
        this.credibidildad = credibidildad;
    }

    public Boolean getAprobado() {
        return aprobado;
    }

    public void setAprobado(Boolean aprobado) {
        this.aprobado = aprobado;
    }

    public int getNivelDrama() {
        return nivelDrama;
    }

    public void setNivelDrama(int nivelDrama) {
        this.nivelDrama = nivelDrama;
    }

    @Override
    public String toString() {
        return "Excusa{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", escusa='" + excusa + '\'' +
                ", diasRetraso=" + diasRetraso +
                ", credibidildad=" + credibidildad +
                ", fechaEntrega=" + fechaEntrega +
                ", aprobado=" + aprobado +
                ", nivelDrama=" + nivelDrama +
                '}';
    }
}
