package com.checkpoint.clima.mapper;

import com.checkpoint.clima.dto.request.CidadeRequestDTO;
import com.checkpoint.clima.dto.response.CidadeResponseDTO;
import com.checkpoint.clima.model.Cidade;
import org.springframework.stereotype.Component;

@Component
public class CidadeMapper {

    public Cidade toEntity(CidadeRequestDTO dto) {
        Cidade cidade = new Cidade();
        cidade.setNome(dto.getNome());
        cidade.setEstado(dto.getEstado());
        cidade.setPais(dto.getPais());
        cidade.setLatitude(dto.getLatitude());
        cidade.setLongitude(dto.getLongitude());
        cidade.setPopulacao(dto.getPopulacao());
        return cidade;
    }

    public CidadeResponseDTO toResponseDTO(Cidade cidade) {
        CidadeResponseDTO dto = new CidadeResponseDTO();
        dto.setId(cidade.getId());
        dto.setNome(cidade.getNome());
        dto.setEstado(cidade.getEstado());
        dto.setPais(cidade.getPais());
        dto.setLatitude(cidade.getLatitude());
        dto.setLongitude(cidade.getLongitude());
        dto.setPopulacao(cidade.getPopulacao());
        return dto;
    }
}
