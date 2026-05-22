package com.checkpoint.clima.mapper;

import com.checkpoint.clima.dto.request.RegistroClimaRequestDTO;
import com.checkpoint.clima.dto.response.RegistroClimaResponseDTO;
import com.checkpoint.clima.model.RegistroClima;
import org.springframework.stereotype.Component;

@Component
public class RegistroClimaMapper {

    public RegistroClima toEntity(RegistroClimaRequestDTO dto) {
        RegistroClima registro = new RegistroClima();
        registro.setCidadeNome(dto.getCidadeNome());
        registro.setTemperaturaCelsius(dto.getTemperaturaCelsius());
        registro.setUmidadePercentual(dto.getUmidadePercentual());
        registro.setCondicao(dto.getCondicao());
        registro.setDataHoraRegistro(dto.getDataHoraRegistro());
        registro.setVelocidadeVentoKmh(dto.getVelocidadeVentoKmh());
        registro.setObservacoes(dto.getObservacoes());
        return registro;
    }

    public RegistroClimaResponseDTO toResponseDTO(RegistroClima registro) {
        RegistroClimaResponseDTO dto = new RegistroClimaResponseDTO();
        dto.setId(registro.getId());
        dto.setCidadeNome(registro.getCidadeNome());
        dto.setTemperaturaCelsius(registro.getTemperaturaCelsius());
        dto.setUmidadePercentual(registro.getUmidadePercentual());
        dto.setCondicao(registro.getCondicao());
        dto.setDataHoraRegistro(registro.getDataHoraRegistro());
        dto.setVelocidadeVentoKmh(registro.getVelocidadeVentoKmh());
        dto.setObservacoes(registro.getObservacoes());
        return dto;
    }
}
