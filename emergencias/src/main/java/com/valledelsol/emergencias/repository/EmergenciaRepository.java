package com.valledelsol.emergencias.repository;

import java.util.*;
import org.springframework.stereotype.Repository;
import com.valledelsol.emergencias.model.Emergencia;

@Repository
public class EmergenciaRepository {

    private List<Emergencia> lista = new ArrayList<>();

    public EmergenciaRepository() {
        lista.add(new Emergencia(1L, "Incendio", "Casa en llamas", "Santiago"));
    }

    public List<Emergencia> findAll() {
        return lista;
    }

    public Emergencia save(Emergencia e) {
        lista.add(e);
        return e;
    }
}