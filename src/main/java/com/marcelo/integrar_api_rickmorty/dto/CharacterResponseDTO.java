package com.marcelo.integrar_api_rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CharacterResponseDTO(InfoDTO info) {}
