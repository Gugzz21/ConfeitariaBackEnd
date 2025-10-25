package com.senac.confeitaria.controller;

import com.senac.confeitaria.dto.request.UsuarioRequest;
import com.senac.confeitaria.dto.response.UsuarioResponse;
import com.senac.confeitaria.entity.Usuario;
import com.senac.confeitaria.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {


    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }


    @GetMapping("/listarTodos")
    public ResponseEntity<List<Usuario>> listarTodosOsUsuarios(){
        return ResponseEntity.ok(usuarioService.listarTodosOsUsuarios());
    }

    @GetMapping("/listarPorId/{id}")
    public ResponseEntity<Usuario> listarUsuario(@PathVariable("id") Integer id){
        return ResponseEntity.ok(usuarioService.listarUsuarioPodId(id));
    }

    @PostMapping("/criarUsuario")
    public ResponseEntity<UsuarioResponse> criarUsuario(@RequestBody UsuarioRequest usuarioRequest){
        return ResponseEntity.ok(usuarioService.criarUsuario(usuarioRequest));
    }
}
