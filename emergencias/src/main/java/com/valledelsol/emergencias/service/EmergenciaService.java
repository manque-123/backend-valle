package com.valledelsol.emergencias.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.valledelsol.emergencias.model.Emergencia;
import com.valledelsol.emergencias.repository.EmergenciaRepository;

@Service
public class EmergenciaService {

    private final EmergenciaRepository repo;

    public EmergenciaService(EmergenciaRepository repo) {
        this.repo = repo;
    }

    public List<Emergencia> listar() {
        return repo.findAll();
    }

    public Emergencia guardar(Emergencia e) {
        return repo.save(e);
    }
}