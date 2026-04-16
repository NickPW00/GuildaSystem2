package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.ClasseEnum;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AventureiroFiltroRequest {

    private Boolean ativo;
    private ClasseEnum classe;
    private Integer nivelMinimo;
    private String nome;
}