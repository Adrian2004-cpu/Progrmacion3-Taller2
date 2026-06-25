package com.cine.repository;



import com.cine.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  TicketRepository
        extends JpaRepository<Ticket,Long>{
}