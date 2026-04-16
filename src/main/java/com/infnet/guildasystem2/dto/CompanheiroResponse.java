package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.EspecieEnum;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanheiroResponse {

    private String nome;
    private EspecieEnum especie;
    private Integer lealdade;
    private Long aventureiroId;
}