package com.marcelo.integrar_api_rickmorty.controller;

import com.marcelo.integrar_api_rickmorty.service.CharacterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CharacterController {

    private final CharacterService characterService;

    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping("/sobreviventes")
    public String getQuantidadeVivos() {
        int count = characterService.obtemSobreviventes();
        return "A quantidade de personagens vivos em Rick and Morty é: " + count;
    }

    @GetMapping("/mortos")
    public String getQuantidadeMortos() {
        int count = characterService.obtemMortos();
        return "A quantidade de personagens que já foram de vasco em Rick and Morty é: " + count;
    }

    @GetMapping("/desconhecidos")
    public String getQuantidadeDesconhecidos() {
        int count = characterService.obtemDesconhecidos();
        return "A quantidade de personagens que tem paradeiro desconhecido é: " + count;
    }

}
