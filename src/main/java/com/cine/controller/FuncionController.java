package com.cine.controller;

import com.cine.model.Funcion;
import com.cine.service.FuncionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funciones")
@CrossOrigin("*")
public class FuncionController {

    private final FuncionService service;

    public FuncionController(FuncionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Funcion> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Funcion buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Funcion guardar(@Valid @RequestBody Funcion funcion) {
        return service.guardar(funcion);
    }

    @PutMapping("/{id}")
    public Funcion actualizar(@PathVariable Long id,
                              @Valid @RequestBody Funcion funcion) {
        funcion.setIdFuncion(id);
        return service.guardar(funcion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}