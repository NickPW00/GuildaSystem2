package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.DangerLevelEnum;
import com.infnet.guildasystem2.enums.MissionStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class UltimaMissaoResponse {

    private Long id;
    private String titulo;
    private MissionStatusEnum status;
    private DangerLevelEnum dangerLevel;
    private LocalDateTime registeredAt;
}