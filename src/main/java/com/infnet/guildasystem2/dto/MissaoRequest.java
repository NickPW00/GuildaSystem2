package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.DangerLevelEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class MissaoRequest {

    @NotNull
    private Long organizationId;

    @NotBlank
    @Size(max = 150)
    private String titulo;

    @NotNull
    private DangerLevelEnum dangerLevel;

    private LocalDate startDate;

    private LocalDate endDate;
}