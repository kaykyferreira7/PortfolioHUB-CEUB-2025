package com.placeti.avaliacao.mapper;

import com.placeti.avaliacao.dto.CommerceDTO;
import com.placeti.avaliacao.model.Comercio;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CommerceMapper {

    @Mapping(target = "cidadeId", source = "cidade.id")
    CommerceDTO toDto(Comercio comercio);

    @Mapping(target = "cidade", ignore = true)
    Comercio toEntity(CommerceDTO dto);

    List<CommerceDTO> toDtoList(List<Comercio> comercios);
}
