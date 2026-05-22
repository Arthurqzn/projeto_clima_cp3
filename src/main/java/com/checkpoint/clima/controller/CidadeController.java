package com.checkpoint.clima.controller;

import com.checkpoint.clima.dto.request.CidadeRequestDTO;
import com.checkpoint.clima.dto.response.CidadeResponseDTO;
import com.checkpoint.clima.mapper.CidadeMapper;
import com.checkpoint.clima.model.Cidade;
import com.checkpoint.clima.repository.CidadeRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/cidades")
@Tag(name = "Cidades", description = "Operações CRUD para Cidades")
public class CidadeController {

    @Autowired
    private CidadeRepository cidadeRepository;

    @Autowired
    private CidadeMapper cidadeMapper;

    // GET - Buscar todas as cidades
    @GetMapping
    @Operation(summary = "Listar todas as cidades")
    public ResponseEntity<List<CidadeResponseDTO>> findAll() {
        List<CidadeResponseDTO> cidades = cidadeRepository.findAll()
                .stream()
                .map(cidadeMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(cidades);
    }

    // GET - Buscar cidade por ID
    @GetMapping("/{id}")
    @Operation(summary = "Buscar cidade por ID")
    public ResponseEntity<CidadeResponseDTO> findById(@PathVariable Long id) {
        Optional<Cidade> cidade = cidadeRepository.findById(id);
        return cidade.map(c -> ResponseEntity.ok(cidadeMapper.toResponseDTO(c)))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Criar nova cidade
    @PostMapping
    @Operation(summary = "Criar nova cidade")
    public ResponseEntity<CidadeResponseDTO> create(@RequestBody CidadeRequestDTO dto) {
        Cidade cidade = cidadeMapper.toEntity(dto);
        Cidade salva = cidadeRepository.save(cidade);
        return ResponseEntity.status(HttpStatus.CREATED).body(cidadeMapper.toResponseDTO(salva));
    }

    // PUT - Atualizar cidade
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar cidade existente")
    public ResponseEntity<CidadeResponseDTO> update(@PathVariable Long id, @RequestBody CidadeRequestDTO dto) {
        Optional<Cidade> optional = cidadeRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Cidade cidade = optional.get();
        cidade.setNome(dto.getNome());
        cidade.setEstado(dto.getEstado());
        cidade.setPais(dto.getPais());
        cidade.setLatitude(dto.getLatitude());
        cidade.setLongitude(dto.getLongitude());
        cidade.setPopulacao(dto.getPopulacao());
        Cidade salva = cidadeRepository.save(cidade);
        return ResponseEntity.ok(cidadeMapper.toResponseDTO(salva));
    }

    // DELETE - Remover cidade
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar cidade por ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!cidadeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        cidadeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
