package com.senac.confeitaria.service;

import com.senac.confeitaria.repository.IngredienteRepository;
import org.springframework.stereotype.Service;

@Service
public class IngredienteService {

    public IngredienteRepository ingredienteRepository;

    public IngredienteService(IngredienteRepository ingredienteRepository){
        this.ingredienteRepository = ingredienteRepository;
    }
}
