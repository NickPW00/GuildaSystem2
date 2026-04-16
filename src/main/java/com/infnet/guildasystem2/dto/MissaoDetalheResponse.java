package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.DangerLevelEnum;
import com.infnet.guildasystem2.enums.MissionStatusEnum;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class MissaoDetalheResponse {

    private Long id;
    private Long organizationId;
    private String titulo;
    private DangerLevelEnum dangerLevel;
    private MissionStatusEnum status;
    private LocalDateTime createdAt;
    private LocalDate startDate;
    private LocalDate endDate;

    private List<ParticipanteResponse> participantes;
}