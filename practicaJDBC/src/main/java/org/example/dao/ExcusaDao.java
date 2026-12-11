package org.example.dao;

import org.example.model.Excusa;

import java.util.List;

public interface ExcusaDao {
    List<Excusa> consutaBasica();
    List<Excusa> consutaLikeBetween();
    List<Excusa> consutaIsNull();
    List<Excusa> consutaAvanzada();
}
