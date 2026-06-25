package com.cine.repository;
import com.cine.model.Membresia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembresiaRepository
        extends JpaRepository<Membresia,Long>{
}