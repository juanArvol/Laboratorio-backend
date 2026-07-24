package com.Laboratorio_backend.laboratorio.service;
import org.springframework.stereotype.Service;

import com.Laboratorio_backend.laboratorio.entity.Usuario;
import com.Laboratorio_backend.laboratorio.repository.UsuarioRepository;

import java.util.*;

@Service 
public class UsuarioService{

    private final UsuarioRepository r;
    
    public UsuarioService(UsuarioRepository r){
        this.r=r;
    }

    public List<Usuario> listar(){
        return r.findAll();
    }

    public Usuario guardar(Usuario u){
        return r.save(u);
    }

    public void eliminar(Integer id){
        r.deleteById(id);
    }

    public Usuario buscarPorId(Integer id) {
        return r.findById(id).orElse(null);
    }

    public Usuario actualizar(Integer id, Usuario u) {
        Usuario usuario = r.findById(id).orElse(null);

        if (usuario == null) {
            return null;
        }

        usuario.setNombre(u.getNombre());
        usuario.setCorreo(u.getCorreo());
        usuario.setTelefono(u.getTelefono());
        usuario.setFechaNacimiento(u.getFechaNacimiento());
        usuario.setCiudad(u.getCiudad());

        return r.save(usuario);
    }
    
}
