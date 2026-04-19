package com.placeti.avaliacao.mapper;

import com.placeti.avaliacao.dto.CityDTO;
import com.placeti.avaliacao.model.Cidade;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CityMapper {
    CityDTO toDto(Cidade cidade);

    Cidade toEntity(CityDTO dto);

    List<CityDTO> toDtoList(List<Cidade> cidades);
}
