package com.senac.confeitaria.controller;

import com.senac.confeitaria.entity.Bolo;
import com.senac.confeitaria.service.BoloService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bolo")
public class BoloController {

    private final BoloService boloService;

    public BoloController(BoloService boloService){
        this.boloService = boloService;
    }

    @GetMapping("/listarTodos")
    public ResponseEntity<List<Bolo>> listarTodos(){
        return ResponseEntity.ok(boloService.listarBolos());
    }
}
