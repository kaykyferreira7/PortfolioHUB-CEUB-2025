package com.placeti.avaliacao.service;

import com.placeti.avaliacao.dto.CityDTO;
import com.placeti.avaliacao.mapper.CityMapper;
import com.placeti.avaliacao.model.Cidade;
import com.placeti.avaliacao.repository.CidadeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CidadeServiceTest {

    @Mock
    private CidadeRepository cidadeRepository;

    @Mock
    private CityMapper cityMapper;

    @InjectMocks
    private CidadeService cidadeService;

    private Cidade cidade;
    private CityDTO dto;

    @BeforeEach
    void setup() {
        cidade = new Cidade();
        cidade.setId(1L);
        cidade.setNome("Brasilia");
        cidade.setUf("DF");
        cidade.setCapital(true);

        dto = new CityDTO(1L, "Brasilia", "DF", true);
    }

    @Test
    void pesquisarCidade_deveRetornarDto() {
        when(cidadeRepository.findById(1L)).thenReturn(Optional.of(cidade));
        when(cityMapper.toDto(cidade)).thenReturn(dto);

        CityDTO resultado = cidadeService.pesquisarCidade(1L);

        assertEquals(dto, resultado);
        verify(cidadeRepository).findById(1L);
        verify(cityMapper).toDto(cidade);
    }

    @Test
    void pesquisarCidades_deveRetornarListaMapeada() {
        when(cidadeRepository.findAll()).thenReturn(List.of(cidade));
        when(cityMapper.toDtoList(List.of(cidade))).thenReturn(List.of(dto));

        List<CityDTO> resultado = cidadeService.pesquisarCidades();

        assertEquals(1, resultado.size());
        assertEquals(dto, resultado.get(0));
        verify(cidadeRepository).findAll();
        verify(cityMapper).toDtoList(List.of(cidade));
    }

    @Test
    void incluirCidade_deveSalvarComIdNulo() {
        CityDTO novoDto = new CityDTO(null, "Goiânia", "GO", true);
        Cidade novaCidade = new Cidade();
        novaCidade.setNome("Goiânia");
        novaCidade.setUf("GO");
        novaCidade.setCapital(true);

        Cidade salva = new Cidade();
        salva.setId(2L);
        salva.setNome("Goiânia");
        salva.setUf("GO");
        salva.setCapital(true);

        CityDTO dtoSalvo = new CityDTO(2L, "Goiânia", "GO", true);

        when(cityMapper.toEntity(novoDto)).thenReturn(novaCidade);
        when(cidadeRepository.save(novaCidade)).thenReturn(salva);
        when(cityMapper.toDto(salva)).thenReturn(dtoSalvo);

        CityDTO resultado = cidadeService.incluirCidade(novoDto);

        assertEquals(2L, resultado.id());
        verify(cidadeRepository).save(novaCidade);
        assertNull(novaCidade.getId());
    }

    @Test
    void alterarCidade_deveAtualizarQuandoCidadeExiste() {
        CityDTO atualizacao = new CityDTO(1L, "Brasilia Atualizada", "DF", false);

        when(cidadeRepository.findById(1L)).thenReturn(Optional.of(cidade));
        when(cidadeRepository.save(cidade)).thenReturn(cidade);
        when(cityMapper.toDto(cidade)).thenReturn(new CityDTO(1L, "Brasilia Atualizada", "DF", false));

        CityDTO resultado = cidadeService.alterarCidade(atualizacao);

        assertEquals("Brasilia Atualizada", resultado.nome());
        assertFalse(resultado.capital());
        verify(cidadeRepository).save(cidade);
    }

    @Test
    void excluirCidade_deveRemoverQuandoExiste() {
        when(cidadeRepository.existsById(1L)).thenReturn(true);

        cidadeService.excluirCidade(1L);

        verify(cidadeRepository).deleteById(1L);
    }

    @Test
    void excluirCidade_deveLancarExcecaoQuandoNaoExiste() {
        when(cidadeRepository.existsById(99L)).thenReturn(false);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> cidadeService.excluirCidade(99L));

        assertTrue(ex.getMessage().contains("99"));
        verify(cidadeRepository, never()).deleteById(anyLong());
    }
}
