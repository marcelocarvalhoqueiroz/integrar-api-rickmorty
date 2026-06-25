package com.marcelo.integrar_api_rickmorty.service;


import com.marcelo.integrar_api_rickmorty.dto.CharacterResponseDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CharacterService {
    private final RestTemplate restTemplate;

    public CharacterService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public int obtemSobreviventes() {
        String url = "https://rickandmortyapi.com/api/character/?status=alive";
        CharacterResponseDTO response = restTemplate.getForObject(url, CharacterResponseDTO.class);
        return (response != null && response.info() != null) ? response.info().count() : 0;
    }

    public int obtemMortos() {
        String url = "https://rickandmortyapi.com/api/character/?status=dead";
        CharacterResponseDTO response = restTemplate.getForObject(url, CharacterResponseDTO.class);
        return (response != null && response.info() != null) ? response.info().count() : 0;
    }

    public int obtemDesconhecidos(){
        String url = "https://rickandmortyapi.com/api/character/?status=unknown";
        CharacterResponseDTO response = restTemplate.getForObject(url, CharacterResponseDTO.class);
        return (response != null && response.info() != null) ? response.info().count() : 0;
    }
}
