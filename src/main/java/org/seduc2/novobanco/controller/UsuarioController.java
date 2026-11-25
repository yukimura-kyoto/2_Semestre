package org.seduc2.novobanco.controller;

import org.seduc2.novobanco.model.Usuario;
import org.seduc2.novobanco.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class UsuarioController {

    private final UsuarioService service;
    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public Usuario criar(@RequestBody Usuario a){
        return service.criar(a);
    }

    @GetMapping
    public List<Usuario> listar(){
        return service.listar();
    }
}
