package com.checkpoint.clima.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroClimaResponseDTO {

    private Long id;
    private String cidadeNome;
    private Double temperaturaCelsius;
    private Integer umidadePercentual;
    private String condicao;
    private LocalDateTime dataHoraRegistro;
    private Double velocidadeVentoKmh;
    private String observacoes;
}
