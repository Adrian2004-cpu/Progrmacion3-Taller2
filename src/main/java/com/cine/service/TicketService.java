package com.cine.service;

import com.cine.model.Ticket;
import com.cine.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    public List<Ticket> listar() {
        return repository.findAll();
    }

    public Ticket buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Ticket guardar(Ticket ticket) {
        return repository.save(ticket);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}