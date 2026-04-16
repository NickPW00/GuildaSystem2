package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.ClasseEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AventureiroListagemResponse {

    private Long id;
    private String nome;
    private ClasseEnum classe;
    private Integer nivel;
    private boolean ativo;
}