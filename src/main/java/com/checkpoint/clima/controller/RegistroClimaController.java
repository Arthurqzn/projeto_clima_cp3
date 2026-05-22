package com.checkpoint.clima.controller;

import com.checkpoint.clima.dto.request.RegistroClimaRequestDTO;
import com.checkpoint.clima.dto.response.RegistroClimaResponseDTO;
import com.checkpoint.clima.mapper.RegistroClimaMapper;
import com.checkpoint.clima.model.RegistroClima;
import com.checkpoint.clima.repository.RegistroClimaRepository;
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
@RequestMapping("/registros-clima")
@Tag(name = "Registros de Clima", description = "Operações CRUD para Registros Climáticos")
public class RegistroClimaController {

    @Autowired
    private RegistroClimaRepository registroClimaRepository;

    @Autowired
    private RegistroClimaMapper registroClimaMapper;

    // GET - Buscar todos os registros
    @GetMapping
    @Operation(summary = "Listar todos os registros climáticos")
    public ResponseEntity<List<RegistroClimaResponseDTO>> findAll() {
        List<RegistroClimaResponseDTO> registros = registroClimaRepository.findAll()
                .stream()
                .map(registroClimaMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(registros);
    }

    // GET - Buscar registro por ID
    @GetMapping("/{id}")
    @Operation(summary = "Buscar registro climático por ID")
    public ResponseEntity<RegistroClimaResponseDTO> findById(@PathVariable Long id) {
        Optional<RegistroClima> registro = registroClimaRepository.findById(id);
        return registro.map(r -> ResponseEntity.ok(registroClimaMapper.toResponseDTO(r)))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Criar novo registro
    @PostMapping
    @Operation(summary = "Criar novo registro climático")
    public ResponseEntity<RegistroClimaResponseDTO> create(@RequestBody RegistroClimaRequestDTO dto) {
        RegistroClima registro = registroClimaMapper.toEntity(dto);
        RegistroClima salvo = registroClimaRepository.save(registro);
        return ResponseEntity.status(HttpStatus.CREATED).body(registroClimaMapper.toResponseDTO(salvo));
    }

    // PUT - Atualizar registro
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar registro climático existente")
    public ResponseEntity<RegistroClimaResponseDTO> update(@PathVariable Long id, @RequestBody RegistroClimaRequestDTO dto) {
        Optional<RegistroClima> optional = registroClimaRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        RegistroClima registro = optional.get();
        registro.setCidadeNome(dto.getCidadeNome());
        registro.setTemperaturaCelsius(dto.getTemperaturaCelsius());
        registro.setUmidadePercentual(dto.getUmidadePercentual());
        registro.setCondicao(dto.getCondicao());
        registro.setDataHoraRegistro(dto.getDataHoraRegistro());
        registro.setVelocidadeVentoKmh(dto.getVelocidadeVentoKmh());
        registro.setObservacoes(dto.getObservacoes());
        RegistroClima salvo = registroClimaRepository.save(registro);
        return ResponseEntity.ok(registroClimaMapper.toResponseDTO(salvo));
    }

    // DELETE - Remover registro
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar registro climático por ID")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!registroClimaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        registroClimaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
