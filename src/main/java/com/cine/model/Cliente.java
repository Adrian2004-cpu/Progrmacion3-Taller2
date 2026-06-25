package com.cine.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.List;

@Entity
@Table(name="clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;

    @NotBlank(message="Nombre obligatorio")
    @Size(min=3,max=50)
    private String nombre;

    @NotBlank(message="Apellido obligatorio")
    private String apellido;

    @Email(message="Correo inválido")
    @NotBlank(message="Correo obligatorio")
    private String correo;

    @Pattern(
            regexp="^[0-9]{10}$",
            message="Debe tener 10 dígitos"
    )
    private String telefono;


    @OneToOne
    @JoinColumn(name = "membresia_id")
    private Membresia membresia;

    @OneToMany(mappedBy = "cliente")
    private List<Ticket> tickets;

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;

    }
}
