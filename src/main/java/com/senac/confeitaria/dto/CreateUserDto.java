package com.senac.confeitaria.dto;

import com.senac.confeitaria.entity.RoleName;

public record CreateUserDto(
        String login,

        String senha,

        RoleName role
) {



}
