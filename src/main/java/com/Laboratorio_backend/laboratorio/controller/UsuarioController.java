package com.Laboratorio_backend.laboratorio.controller;
import org.springframework.web.bind.annotation.*;

import com.Laboratorio_backend.laboratorio.entity.Usuario;
import com.Laboratorio_backend.laboratorio.service.UsuarioService;

import java.util.*;

@RestController 
@RequestMapping("/usuarios") 

public class UsuarioController{

    private final UsuarioService s;
    public UsuarioController(UsuarioService s){
        this.s=s;
    }

@GetMapping 
    public List<Usuario> listar(){
        return s.listar();
    }

@PostMapping 
    public Usuario guardar(@RequestBody Usuario u){
        return s.guardar(u);
    }

@DeleteMapping("/{id}") 
    public void eliminar(@PathVariable Integer id){
        s.eliminar(id);
    }

@GetMapping("/{id}")
    public Usuario buscarPorId(@PathVariable Integer id) {
        return s.buscarPorId(id);
    }

@PutMapping("/{id}")
    public Usuario actualizar(
        @PathVariable Integer id,
        @RequestBody Usuario u) {

        return s.actualizar(id, u);
    }
}
