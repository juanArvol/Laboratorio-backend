package com.Laboratorio_backend.laboratorio.entity;

import jakarta.persistence.*;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String correo;
    private String telefono;

    private String fechaNacimiento;
    private String ciudad;

    public Usuario(){}

    public Integer getId(){ return id; }
    public void setId(Integer id){ this.id=id; }

    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre=nombre; }

    public String getCorreo(){ return correo; }
    public void setCorreo(String correo){ this.correo=correo; }

    public String getTelefono(){ return telefono; }
    public void setTelefono(String telefono){ this.telefono=telefono; }

    public String getFechaNacimiento(){ return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento){
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCiudad(){ return ciudad; }
    public void setCiudad(String ciudad){
        this.ciudad = ciudad;
    }
}