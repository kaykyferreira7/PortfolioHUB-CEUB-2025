package com.placeti.avaliacao.service;

import com.placeti.avaliacao.dto.CommerceDTO;
import com.placeti.avaliacao.mapper.CommerceMapper;
import com.placeti.avaliacao.model.Cidade;
import com.placeti.avaliacao.model.Comercio;
import com.placeti.avaliacao.repository.CidadeRepository;
import com.placeti.avaliacao.repository.ComercioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComercioService {

    private final ComercioRepository comercioRepository;
    private final CidadeRepository cidadeRepository;
    private final CommerceMapper commerceMapper;

    public ComercioService(
            ComercioRepository comercioRepository,
            CidadeRepository cidadeRepository,
            CommerceMapper commerceMapper
    ) {
        this.comercioRepository = comercioRepository;
        this.cidadeRepository = cidadeRepository;
        this.commerceMapper = commerceMapper;
    }

    public CommerceDTO buscarPeloId(Long id) {
        Comercio comercio = comercioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Comercio nao encontrado para id " + id));
        return commerceMapper.toDto(comercio);
    }

    public List<CommerceDTO> listarComercios() {
        return commerceMapper.toDtoList(comercioRepository.findAll());
    }

    public CommerceDTO incluirComercio(CommerceDTO dto) {
        Comercio comercio = commerceMapper.toEntity(dto);
        comercio.setId(null);
        comercio.setCidade(buscarCidadePorId(dto.cidadeId()));
        return commerceMapper.toDto(comercioRepository.save(comercio));
    }

    public CommerceDTO alterarComercio(CommerceDTO dto) {
        if (dto.id() == null) {
            throw new IllegalArgumentException("Id do comercio e obrigatorio para alteracao");
        }
        Comercio comercio = comercioRepository.findById(dto.id())
                .orElseThrow(() -> new IllegalArgumentException("Comercio nao encontrado para id " + dto.id()));

        comercio.setNomeComercio(dto.nomeComercio());
        comercio.setNomeResponsavel(dto.nomeResponsavel());
        comercio.setTipo(dto.tipo());
        comercio.setCidade(buscarCidadePorId(dto.cidadeId()));

        return commerceMapper.toDto(comercioRepository.save(comercio));
    }

    public void excluirComercio(Long id) {
        if (!comercioRepository.existsById(id)) {
            throw new IllegalArgumentException("Comercio nao encontrado para id " + id);
        }
        comercioRepository.deleteById(id);
    }

    private Cidade buscarCidadePorId(Long cidadeId) {
        if (cidadeId == null) {
            throw new IllegalArgumentException("cidadeId e obrigatorio");
        }
        return cidadeRepository.findById(cidadeId)
                .orElseThrow(() -> new IllegalArgumentException("Cidade nao encontrada para id " + cidadeId));
    }
}
