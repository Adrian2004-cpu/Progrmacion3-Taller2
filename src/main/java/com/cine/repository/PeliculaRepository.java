package com.cine.repository;

import com.cine.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  PeliculaRepository
        extends JpaRepository<Pelicula,Long>{
}