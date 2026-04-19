package com.placeti.avaliacao.controller;

import com.placeti.avaliacao.dto.CommerceDTO;
import com.placeti.avaliacao.service.ComercioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/comercios")
public class ComercioController {

    private final ComercioService comercioService;

    public ComercioController(ComercioService comercioService) {
        this.comercioService = comercioService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommerceDTO> buscarPeloId(@PathVariable Long id) {
        return ResponseEntity.ok(comercioService.buscarPeloId(id));
    }

    @GetMapping
    public List<CommerceDTO> listarComercios() {
        return comercioService.listarComercios();
    }

    @PostMapping
    public ResponseEntity<CommerceDTO> incluirComercio(@RequestBody CommerceDTO dto) {
        return ResponseEntity.ok(comercioService.incluirComercio(dto));
    }

    @PutMapping
    public ResponseEntity<CommerceDTO> alterarComercio(@RequestBody CommerceDTO dto) {
        return ResponseEntity.ok(comercioService.alterarComercio(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirComercio(@PathVariable Long id) {
        comercioService.excluirComercio(id);
        return ResponseEntity.noContent().build();
    }
}
