package com.infnet.guildasystem2.controller;

import com.infnet.guildasystem2.dto.*;
import com.infnet.guildasystem2.enums.DangerLevelEnum;
import com.infnet.guildasystem2.enums.MissionStatusEnum;
import com.infnet.guildasystem2.model.aventura.Missao;
import com.infnet.guildasystem2.service.MissaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/aventura/missoes")
@RequiredArgsConstructor
public class MissaoController {

    private final MissaoService missaoService;

    @PostMapping
    public ResponseEntity<MissaoResponse> cadastrar(@RequestBody @Valid MissaoRequest request) {
        Missao missao = toEntity(request);
        Missao salva = missaoService.cadastrar(missao);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(salva));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MissaoResponse> buscarPorId(@PathVariable Long id) {
        Missao missao = missaoService.buscarPorId(id);
        return ResponseEntity.ok(toResponse(missao));
    }

    @GetMapping("/{id}/detalhe")
    public ResponseEntity<MissaoDetalheResponse> buscarDetalhe(@PathVariable Long id) {
        return ResponseEntity.ok(missaoService.buscarDetalhe(id));
    }

    @GetMapping("/organizacao/{organizationId}")
    public ResponseEntity<Page<RelatorioMissaoResponse>> buscarComFiltros(
            @PathVariable Long organizationId,
            @RequestParam(required = false) MissionStatusEnum status,
            @RequestParam(required = false) DangerLevelEnum dangerLevel,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim,
            @PageableDefault(size = 10, sort = "titulo") Pageable pageable) {
        return ResponseEntity.ok(missaoService.buscarComFiltros(
                organizationId, status, dangerLevel, dataInicio, dataFim, pageable));
    }

    @GetMapping("/organizacao/{organizationId}/relatorio")
    public ResponseEntity<List<RelatorioMissaoResponse>> gerarRelatorio(
            @PathVariable Long organizationId,
            @ModelAttribute RelatorioMissaoFiltroRequest filtro) {
        return ResponseEntity.ok(missaoService.gerarRelatorio(organizationId, filtro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MissaoResponse> atualizar(@PathVariable Long id,
                                                    @RequestBody @Valid MissaoRequest request) {
        Missao dados = toEntity(request);
        Missao atualizada = missaoService.atualizar(id, dados);
        return ResponseEntity.ok(toResponse(atualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        missaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    private Missao toEntity(MissaoRequest request) {
        Missao missao = new Missao();
        missao.setOrganizationId(request.getOrganizationId());
        missao.setTitulo(request.getTitulo());
        missao.setDangerLevel(request.getDangerLevel());
        missao.setStartDate(request.getStartDate());
        missao.setEndDate(request.getEndDate());
        return missao;
    }

    private MissaoResponse toResponse(Missao missao) {
        MissaoResponse response = new MissaoResponse();
        response.setId(missao.getId());
        response.setOrganizationId(missao.getOrganizationId());
        response.setTitulo(missao.getTitulo());
        response.setDangerLevel(missao.getDangerLevel());
        response.setStatus(missao.getStatus());
        response.setCreatedAt(missao.getCreatedAt());
        response.setStartDate(missao.getStartDate());
        response.setEndDate(missao.getEndDate());
        return response;
    }
}