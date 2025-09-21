package br.com.meusistema.api.controller;

import br.com.meusistema.api.dtos.FornecedorRequestDTO;
import br.com.meusistema.api.dtos.FornecedorResponseDTO;
import br.com.meusistema.api.model.Fornecedor;
import br.com.meusistema.api.service.FornecedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/fornecedores")
@RequiredArgsConstructor // para injetar no construtor
public class FornecedorController {

    private final FornecedorService fornecedorService;

    @PostMapping
    public ResponseEntity<FornecedorResponseDTO> criarFornecedor(@Valid @RequestBody FornecedorRequestDTO fornecedorRequestDTO) {
        FornecedorResponseDTO fornecedorCriado = fornecedorService.criarFornecedor(fornecedorRequestDTO);
        return ResponseEntity.status(201).body(fornecedorCriado);
    }

    @GetMapping
    public ResponseEntity<List<FornecedorResponseDTO>> listarTodosFornecedores() {
        return ResponseEntity.ok(fornecedorService.listarTodosFornecedores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FornecedorResponseDTO> buscarFornecedorPorId (@PathVariable Long id) {
        return ResponseEntity.ok(fornecedorService.buscarFornecedorPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FornecedorResponseDTO> atualizarFornecedorPorId(@PathVariable Long id, @Valid @RequestBody FornecedorRequestDTO fornecedorRequestDTO) {
        return ResponseEntity.ok(fornecedorService.atualizarFornecedorPorId(id, fornecedorRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarFornecedorPorId (@PathVariable Long id) {
        fornecedorService.deletarFornecedorPorId(id);
        return ResponseEntity.noContent().build();
    }
}
