package com.senac.confeitaria.service;

import com.senac.confeitaria.entity.Ingrediente;
import com.senac.confeitaria.repository.IngredienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredienteService {

    public IngredienteRepository ingredienteRepository;

    public IngredienteService(IngredienteRepository ingredienteRepository){
        this.ingredienteRepository = ingredienteRepository;
    }

    public List<Ingrediente> listarIngredientes(){
        return ingredienteRepository.findAll();
    }

}
