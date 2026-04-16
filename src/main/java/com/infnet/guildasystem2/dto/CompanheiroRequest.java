package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.EspecieEnum;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanheiroRequest {

    @NotBlank
    @Size(max = 120)
    private String nome;

    @NotNull
    private EspecieEnum especie;

    @NotNull
    @Min(0)
    @Max(100)
    private Integer lealdade;
}