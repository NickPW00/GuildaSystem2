package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.MissionRoleEnum;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ParticipanteResponse {

    private Long aventureiroId;
    private String nomeAventureiro;
    private MissionRoleEnum role;
    private BigDecimal goldReward;
    private boolean mvp;
}
