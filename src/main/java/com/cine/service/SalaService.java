package com.cine.service;

import com.cine.model.Sala;
import com.cine.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaService {

    private final SalaRepository repository;

    public SalaService(SalaRepository repository) {
        this.repository = repository;
    }

    public List<Sala> listar() {
        return repository.findAll();
    }

    public Sala buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Sala guardar(Sala sala) {
        return repository.save(sala);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}