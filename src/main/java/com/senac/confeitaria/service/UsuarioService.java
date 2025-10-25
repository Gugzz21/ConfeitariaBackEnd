package com.senac.confeitaria.service;


import com.senac.confeitaria.dto.request.UsuarioRequest;
import com.senac.confeitaria.dto.response.UsuarioResponse;
import com.senac.confeitaria.entity.Role;
import com.senac.confeitaria.entity.RoleName;
import com.senac.confeitaria.entity.Usuario;
import com.senac.confeitaria.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RoleService roleService;

    public UsuarioService(UsuarioRepository usuarioRepository,RoleService roleService){
        this.usuarioRepository = usuarioRepository;
        this.roleService = roleService;

    }

    //Método para Listar Usuário
    public List<Usuario> listarTodosOsUsuarios(){
        return usuarioRepository.findAll();
    }

    //Método para listar determinado usuário
    public Usuario listarUsuarioPodId(Integer id){
        return usuarioRepository.findById(id).orElse(null);
    }

    //Método para criar usuário
    public UsuarioResponse criarUsuario(UsuarioRequest usuarioRequest){
        Usuario usuarioSalvo = new Usuario();

        usuarioSalvo.setLogin(usuarioRequest.getLogin());
        usuarioSalvo.setSenha(usuarioRequest.getSenha());
        usuarioSalvo.setStatus(usuarioRequest.getStatus());

        Role role;
        RoleName roleName = usuarioRequest.getRole();
        role = roleService.getRolesByName(roleName);
        usuarioSalvo.setRoles(List.of(role));

        Usuario usuarioTemp = usuarioRepository.save(usuarioSalvo);
        UsuarioResponse usuarioResponse = new UsuarioResponse();

        usuarioResponse.setLogin(usuarioTemp.getLogin());
        usuarioResponse.setSenha(usuarioTemp.getSenha());
        usuarioResponse.setStatus(usuarioTemp.getStatus());
        usuarioResponse.setRole((Role) usuarioTemp.getRoles());


        return usuarioResponse;

    }








}
