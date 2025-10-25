package com.senac.confeitaria.service;

import com.senac.confeitaria.entity.Bolo;
import com.senac.confeitaria.repository.BoloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoloService {
    private final BoloRepository boloRepository;

    public BoloService(BoloRepository boloRepository){
        this.boloRepository = boloRepository;
    }

    public List<Bolo> listarBolos(){
        return boloRepository.findAll();
    }


}
