package com.checkpoint.clima.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CidadeResponseDTO {

    private Long id;
    private String nome;
    private String estado;
    private String pais;
    private Double latitude;
    private Double longitude;
    private Long populacao;
}
