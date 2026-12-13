package org.example.dao;

import org.example.model.Excusa;

import java.util.List;

public interface ExcusaDao {
    List<Excusa> consultantBasic();
    List<Excusa> consultantLikeBetween();
    List<Excusa> consultantIsNull();
    List<Excusa> consultantAvanzada();
}
