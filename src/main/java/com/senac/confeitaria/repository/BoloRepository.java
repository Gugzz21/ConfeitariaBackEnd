package com.senac.confeitaria.repository;

import com.senac.confeitaria.entity.Bolo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoloRepository extends JpaRepository<Bolo, Integer> {



}
