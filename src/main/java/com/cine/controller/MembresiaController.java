package com.cine.controller;

import com.cine.model.Membresia;
import com.cine.service.MembresiaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/membresias")
@CrossOrigin("*")
public class MembresiaController {

    private final MembresiaService service;

    public MembresiaController(MembresiaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Membresia> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Membresia buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Membresia guardar(@Valid @RequestBody Membresia membresia) {
        return service.guardar(membresia);
    }

    @PutMapping("/{id}")
    public Membresia actualizar(@PathVariable Long id,
                                @Valid @RequestBody Membresia membresia) {
        membresia.setIdMembresia(id);
        return service.guardar(membresia);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}