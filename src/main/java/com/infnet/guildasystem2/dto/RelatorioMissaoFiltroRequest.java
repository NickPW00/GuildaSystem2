package com.infnet.guildasystem2.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RelatorioMissaoFiltroRequest {

    private LocalDate dataInicio;
    private LocalDate dataFim;
}