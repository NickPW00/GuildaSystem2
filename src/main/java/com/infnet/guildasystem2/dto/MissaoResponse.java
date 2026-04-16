package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.DangerLevelEnum;
import com.infnet.guildasystem2.enums.MissionStatusEnum;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class MissaoResponse {

    private Long id;
    private Long organizationId;
    private String titulo;
    private DangerLevelEnum dangerLevel;
    private MissionStatusEnum status;
    private LocalDateTime createdAt;
    private LocalDate startDate;
    private LocalDate endDate;
}