package com.placeti.avaliacao.service;

import com.placeti.avaliacao.dto.CityDTO;
import com.placeti.avaliacao.mapper.CityMapper;
import com.placeti.avaliacao.model.Cidade;
import com.placeti.avaliacao.repository.CidadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CidadeService {

    private final CidadeRepository cidadeRepository;
    private final CityMapper cityMapper;

    public CidadeService(CidadeRepository cidadeRepository, CityMapper cityMapper) {
        this.cidadeRepository = cidadeRepository;
        this.cityMapper = cityMapper;
    }

    public CityDTO pesquisarCidade(Long id) {
        Cidade cidade = cidadeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cidade nao encontrada para id " + id));
        return cityMapper.toDto(cidade);
    }

    public List<CityDTO> pesquisarCidades() {
        return cityMapper.toDtoList(cidadeRepository.findAll());
    }

    public CityDTO incluirCidade(CityDTO dto) {
        Cidade cidade = cityMapper.toEntity(dto);
        cidade.setId(null);
        return cityMapper.toDto(cidadeRepository.save(cidade));
    }

    public CityDTO alterarCidade(CityDTO dto) {
        if (dto.id() == null) {
            throw new IllegalArgumentException("Id da cidade e obrigatorio para alteracao");
        }

        Cidade cidade = cidadeRepository.findById(dto.id())
                .orElseThrow(() -> new IllegalArgumentException("Cidade nao encontrada para id " + dto.id()));

        cidade.setNome(dto.nome());
        cidade.setUf(dto.uf());
        cidade.setCapital(dto.capital());

        return cityMapper.toDto(cidadeRepository.save(cidade));
    }

    public void excluirCidade(Long idCidade) {
        if (!cidadeRepository.existsById(idCidade)) {
            throw new IllegalArgumentException("Cidade nao encontrada para id " + idCidade);
        }
        cidadeRepository.deleteById(idCidade);
    }
}
