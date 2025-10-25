package com.senac.confeitaria.dto.response;

import com.senac.confeitaria.entity.Role;
import com.senac.confeitaria.entity.RoleName;

public class UsuarioResponse {

    private Integer id;

    private String login;

    private String senha;

    private Integer status;

    private Role roles;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Role getRole() {
        return roles;
    }

    public void setRole(Role role) {
        this.roles = role;
    }
}
