package com.industria.estoque_api.controller;

import com.industria.estoque_api.model.Insumo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/insumos")
public class InsumoController {

    @GetMapping
    public Insumo testarEstoque(){

        Insumo insumoFake = new Insumo ("Parafuso 10mm", "Montagem", 500);

        insumoFake.setId(1L);

        return insumoFake;
    }
}
