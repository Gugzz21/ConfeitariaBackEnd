package com.senac.confeitaria.dto;

import com.senac.confeitaria.entity.Role;

import java.util.List;

public record RecoveryUserDto(
        Long id,
        String login,
        List<Role> roles
) {
}
