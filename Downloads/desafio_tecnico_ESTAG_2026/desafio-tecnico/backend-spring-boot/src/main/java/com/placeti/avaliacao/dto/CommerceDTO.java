package com.placeti.avaliacao.dto;

import com.placeti.avaliacao.model.TipoComercio;

public record CommerceDTO(
        Long id,
        String nomeComercio,
        String nomeResponsavel,
        TipoComercio tipo,
        Long cidadeId
) {
}
