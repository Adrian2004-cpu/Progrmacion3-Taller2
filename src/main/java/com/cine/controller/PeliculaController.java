package com.cine.controller;

import com.cine.model.Pelicula;
import com.cine.service.PeliculaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
@CrossOrigin("*")
public class PeliculaController {

    private final PeliculaService service;

    public PeliculaController(PeliculaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pelicula> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Pelicula buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Pelicula guardar(@Valid @RequestBody Pelicula pelicula) {
        return service.guardar(pelicula);
    }

    @PutMapping("/{id}")
    public Pelicula actualizar(@PathVariable Long id,
                               @Valid @RequestBody Pelicula pelicula) {
        pelicula.setIdPelicula(id);
        return service.guardar(pelicula);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}