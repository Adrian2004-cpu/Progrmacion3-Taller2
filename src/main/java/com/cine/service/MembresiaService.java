package com.cine.service;

import com.cine.model.Membresia;
import com.cine.repository.MembresiaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembresiaService {

    private final MembresiaRepository repository;

    public MembresiaService(MembresiaRepository repository) {
        this.repository = repository;
    }

    public List<Membresia> listar() {
        return repository.findAll();
    }

    public Membresia buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Membresia guardar(Membresia membresia) {
        return repository.save(membresia);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}