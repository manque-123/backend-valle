package com.valledelsol.emergencias.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.valledelsol.emergencias.model.Emergencia;
import com.valledelsol.emergencias.service.EmergenciaService;

@RestController
@RequestMapping("/emergencias")
@CrossOrigin(origins = "*")
public class EmergenciaController {

    private final EmergenciaService service;

    public EmergenciaController(EmergenciaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Emergencia> listar() {
        return service.listar();
    }

    @PostMapping
    public Emergencia crear(@RequestBody Emergencia e) {
        return service.guardar(e);
    }
}