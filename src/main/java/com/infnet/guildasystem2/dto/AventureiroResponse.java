package com.infnet.guildasystem2.dto;

import com.infnet.guildasystem2.enums.ClasseEnum;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AventureiroResponse {

    private Long id;
    private Long organizationId;
    private Long createdBy;
    private String nome;
    private ClasseEnum classe;
    private Integer nivel;
    private boolean ativo;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}