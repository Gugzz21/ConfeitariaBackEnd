package com.senac.confeitaria.service;

import com.senac.confeitaria.entity.Role;
import com.senac.confeitaria.entity.RoleName;
import com.senac.confeitaria.repository.RoleRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role getRolesByName(RoleName roleName){
        return roleRepository.findByNome(roleName).orElse(null);
    }
}
