package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.MissionRoleEnum;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ParticipacaoMissaoRequest {

    @NotNull
    private Long missaoId;

    @NotNull
    private Long aventureiroId;

    @NotNull
    private MissionRoleEnum role;

    @DecimalMin(value = "0.0")
    private BigDecimal goldReward;

    @NotNull
    private Boolean mvp;
}