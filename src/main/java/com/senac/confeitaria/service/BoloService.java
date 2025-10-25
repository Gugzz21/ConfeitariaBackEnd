package com.senac.confeitaria.service;

import com.senac.confeitaria.repository.BoloRepository;
import org.springframework.stereotype.Service;

@Service
public class BoloService {
    private final BoloRepository boloRepository;

    public BoloService(BoloRepository boloRepository){
        this.boloRepository = boloRepository;
    }




}
