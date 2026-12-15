package org.seduc2.novobanco.service;

import org.seduc2.novobanco.model.Usuario;
import org.seduc2.novobanco.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario criar(Usuario a){
        return repository.save(a);
    }

    public List<Usuario> listar(){
        return repository.findAll();
    }

}
