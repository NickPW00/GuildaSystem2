package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.MissionStatusEnum;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RankingFiltroRequest {

    private LocalDate dataInicio;
    private LocalDate dataFim;
    private MissionStatusEnum statusMissao;
}