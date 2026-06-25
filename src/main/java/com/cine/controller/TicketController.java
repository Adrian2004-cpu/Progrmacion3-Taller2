package com.cine.controller;

import com.cine.model.Ticket;
import com.cine.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
@CrossOrigin("*")
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ticket> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Ticket buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Ticket guardar(@Valid @RequestBody Ticket ticket) {
        return service.guardar(ticket);
    }

    @PutMapping("/{id}")
    public Ticket actualizar(@PathVariable Long id,
                             @Valid @RequestBody Ticket ticket) {
        ticket.setIdTicket(id);
        return service.guardar(ticket);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}