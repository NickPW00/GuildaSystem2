package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.DangerLevelEnum;
import com.infnet.guildasystem2.enums.MissionStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class RelatorioMissaoResponse {

    private Long missaoId;
    private String titulo;
    private MissionStatusEnum status;
    private DangerLevelEnum dangerLevel;
    private Integer totalParticipantes;
    private BigDecimal totalRecompensas;
}
