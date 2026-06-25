package com.cine.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name="funciones")
public class Funcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFuncion;

    @NotBlank
    private String fecha;

    @NotBlank
    private String hora;

    @NotBlank
    private String estado;

    @ManyToOne
    @JoinColumn(name="pelicula_id")
    private Pelicula pelicula;

    @ManyToMany
    @JoinTable(
            name="funcion_sala",
            joinColumns=@JoinColumn(name="funcion_id"),
            inverseJoinColumns=@JoinColumn(name="sala_id")
    )
    private List<Sala> salas;

    public Long getIdFuncion() {
        return idFuncion;
    }

    public void setIdFuncion(Long idFuncion) {
        this.idFuncion = idFuncion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    public List<Sala> getSalas() {
        return salas;
    }

    public void setSalas(List<Sala> salas) {
        this.salas = salas;
    }
}