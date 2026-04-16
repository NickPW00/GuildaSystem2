package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.MissionRoleEnum;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class ParticipacaoMissaoResponse {

    private Long missaoId;
    private Long aventureiroId;
    private MissionRoleEnum role;
    private BigDecimal goldReward;
    private boolean mvp;
    private LocalDateTime registeredAt;
}