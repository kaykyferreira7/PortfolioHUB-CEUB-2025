package com.placeti.avaliacao.controller;

import com.placeti.avaliacao.dto.CityDTO;
import com.placeti.avaliacao.service.CidadeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//--------------------------------------------------
/** Endpoint para consultar e manter cidades */
//--------------------------------------------------
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/cidades")
public class CidadeController {

	private final CidadeService cidadeService;

	public CidadeController(CidadeService cidadeService) {
		this.cidadeService = cidadeService;
	}

	//----------------------------------------------------------
	/** Endpoint que retorna uma cidade conforme seu ID */
	//----------------------------------------------------------
	@GetMapping("/{id}")
	public ResponseEntity<CityDTO> buscarPeloId(@PathVariable Long id) {
		return ResponseEntity.ok(cidadeService.pesquisarCidade(id));
	}
	
	//----------------------------------------------------------
	/** Endpoint que retorna todas as cidades cadastradas */
	//----------------------------------------------------------
	@GetMapping
	public List<CityDTO> pesquisarCidades() {
		return cidadeService.pesquisarCidades();
	}
	
	//----------------------------------------------------------
	/** Endpoint para incluir nova cidade */
	//----------------------------------------------------------
	@PostMapping
	public ResponseEntity<CityDTO> incluirCidade(@RequestBody CityDTO cidadeDto) {
		return ResponseEntity.ok(cidadeService.incluirCidade(cidadeDto));
	}	
	
	//----------------------------------------------------------
	/** Endpoint para alterar cidade */
	//----------------------------------------------------------
	@PutMapping
	public ResponseEntity<CityDTO> alterarCidade(@RequestBody CityDTO cidadeDto) {
		return ResponseEntity.ok(cidadeService.alterarCidade(cidadeDto));
	}
	
	//----------------------------------------------------------
	/** Endpoint para excluir uma cidade */
	//----------------------------------------------------------
	@DeleteMapping("/{idCidade}")
	public ResponseEntity<Void> excluirCidade(@PathVariable Long idCidade) {
		cidadeService.excluirCidade(idCidade);
		return ResponseEntity.noContent().build();
	}	
}
