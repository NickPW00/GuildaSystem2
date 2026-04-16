package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.ClasseEnum;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AventureiroPerfilResponse {

    private Long id;
    private Long organizationId;
    private String nome;
    private ClasseEnum classe;
    private Integer nivel;
    private boolean ativo;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private CompanheiroResponse companheiro;

    private Integer totalParticipacoes;
    private UltimaMissaoResponse ultimaMissao;
}