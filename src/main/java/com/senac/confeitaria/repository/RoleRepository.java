package com.senac.confeitaria.repository;

import com.senac.confeitaria.entity.Role;
import com.senac.confeitaria.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {

    Optional<Role> findByNome (RoleName nome);

}
