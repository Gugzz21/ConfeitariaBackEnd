package com.senac.confeitaria.controller;

import com.senac.confeitaria.dto.LoginUserDto;
import com.senac.confeitaria.dto.RecoveryJwtTokenDto;
import com.senac.confeitaria.dto.request.UsuarioRequest;
import com.senac.confeitaria.dto.response.UsuarioResponse;
import com.senac.confeitaria.entity.Usuario;
import com.senac.confeitaria.service.UsuarioService;
import org.springframework.http.HttpStatus;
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


    @GetMapping("/listar")
    public ResponseEntity<List<Usuario>> listarTodosOsUsuarios(){
        return ResponseEntity.ok(usuarioService.listarTodosOsUsuarios());
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<Usuario> listarUsuario(@PathVariable("id") Integer id){
        return ResponseEntity.ok(usuarioService.listarUsuarioPodId(id));
    }

    @PostMapping("/criar")
    public ResponseEntity<UsuarioResponse> criarUsuario(@RequestBody UsuarioRequest usuarioRequest){
        return ResponseEntity.ok(usuarioService.criarUsuario(usuarioRequest));
    }
    @PostMapping("/login")
    public ResponseEntity<RecoveryJwtTokenDto> loginusuario(@RequestBody LoginUserDto loginUserDto){
        RecoveryJwtTokenDto tokenDto = usuarioService.autenticarUsuario(loginUserDto);
        return new ResponseEntity<>(tokenDto, HttpStatus.OK);
    }

}
