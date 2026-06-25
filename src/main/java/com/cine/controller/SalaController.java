package com.cine.controller;

import com.cine.model.Sala;
import com.cine.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salas")
@CrossOrigin("*")
public class SalaController {

    private final SalaService service;

    public SalaController(SalaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Sala> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Sala buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Sala guardar(@Valid @RequestBody Sala sala) {
        return service.guardar(sala);
    }

    @PutMapping("/{id}")
    public Sala actualizar(@PathVariable Long id,
                           @Valid @RequestBody Sala sala) {
        sala.setIdSala(id);
        return service.guardar(sala);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}