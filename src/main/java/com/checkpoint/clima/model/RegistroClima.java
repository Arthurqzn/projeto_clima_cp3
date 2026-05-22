package com.checkpoint.clima.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "registros_clima")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroClima {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cidade_nome", nullable = false, length = 100)
    private String cidadeNome;

    @Column(name = "temperatura_celsius", nullable = false)
    private Double temperaturaCelsius;

    @Column(name = "umidade_percentual", nullable = false)
    private Integer umidadePercentual;

    @Column(name = "condicao", nullable = false, length = 50)
    private String condicao; // Ex: Ensolarado, Nublado, Chuvoso, Tempestade

    @Column(name = "data_hora_registro", nullable = false)
    private LocalDateTime dataHoraRegistro;

    @Column(name = "velocidade_vento_kmh") // nullable = true
    private Double velocidadeVentoKmh;

    @Column(name = "observacoes", columnDefinition = "TEXT") // nullable = true
    private String observacoes;
}
