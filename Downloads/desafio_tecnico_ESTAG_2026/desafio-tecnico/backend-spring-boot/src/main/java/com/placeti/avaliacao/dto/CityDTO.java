package com.placeti.avaliacao.dto;

public record CityDTO(
        Long id,
        String nome,
        String uf,
        Boolean capital
) {
}
