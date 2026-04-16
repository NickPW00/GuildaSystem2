package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.ClasseEnum;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Getter
@Setter
public class AventureiroRequest {

    @NotNull
    private Long organizationId;

    @NotNull
    private Long createdBy;

    @NotBlank
    @Size(max = 120)
    private String nome;

    @NotNull
    private ClasseEnum classe;

    @NotNull
    @Min(1)
    private Integer nivel;
}