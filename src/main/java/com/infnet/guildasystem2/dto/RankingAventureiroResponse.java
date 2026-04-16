package com.infnet.guildasystem2.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class RankingAventureiroResponse {

    private Long aventureiroId;
    private String nomeAventureiro;
    private Integer totalParticipacoes;
    private BigDecimal totalRecompensas;
    private Integer totalDestaques;
}
