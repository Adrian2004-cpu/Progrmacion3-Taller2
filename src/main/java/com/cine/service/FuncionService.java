package com.cine.service;

import com.cine.model.Funcion;
import com.cine.repository.FuncionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionService {

    private final FuncionRepository repository;

    public FuncionService(FuncionRepository repository) {
        this.repository = repository;
    }

    public List<Funcion> listar() {
        return repository.findAll();
    }

    public Funcion buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Funcion guardar(Funcion funcion) {
        return repository.save(funcion);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}