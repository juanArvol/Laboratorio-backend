package com.Laboratorio_backend.laboratorio.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Laboratorio_backend.laboratorio.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario,Integer>{}
