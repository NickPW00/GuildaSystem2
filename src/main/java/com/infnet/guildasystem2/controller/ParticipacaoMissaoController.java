package com.infnet.guildasystem2.controller;

import com.infnet.guildasystem2.dto.ParticipacaoMissaoRequest;
import com.infnet.guildasystem2.dto.ParticipacaoMissaoResponse;
import com.infnet.guildasystem2.dto.RankingAventureiroResponse;
import com.infnet.guildasystem2.dto.RankingFiltroRequest;
import com.infnet.guildasystem2.model.aventura.ParticipacaoMissao;
import com.infnet.guildasystem2.service.ParticipacaoMissaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aventura/participacoes")
@RequiredArgsConstructor
public class ParticipacaoMissaoController {

    private final ParticipacaoMissaoService participacaoMissaoService;

    @PostMapping
    public ResponseEntity<ParticipacaoMissaoResponse> registrar(@RequestBody @Valid ParticipacaoMissaoRequest request) {
        ParticipacaoMissao participacao = toEntity(request);
        ParticipacaoMissao salva = participacaoMissaoService.registrar(
                request.getMissaoId(),
                request.getAventureiroId(),
                participacao
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(salva));
    }

    @GetMapping("/missao/{missaoId}")
    public ResponseEntity<List<ParticipacaoMissaoResponse>> listarPorMissao(@PathVariable Long missaoId) {
        List<ParticipacaoMissaoResponse> response = participacaoMissaoService.listarPorMissao(missaoId)
                .stream().map(this::toResponse).toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/aventureiro/{aventureiroId}")
    public ResponseEntity<List<ParticipacaoMissaoResponse>> listarPorAventureiro(@PathVariable Long aventureiroId) {
        List<ParticipacaoMissaoResponse> response = participacaoMissaoService.listarPorAventureiro(aventureiroId)
                .stream().map(this::toResponse).toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/organizacao/{organizationId}/ranking")
    public ResponseEntity<List<RankingAventureiroResponse>> gerarRanking(
            @PathVariable Long organizationId,
            @ModelAttribute RankingFiltroRequest filtro) {
        return ResponseEntity.ok(participacaoMissaoService.gerarRanking(organizationId, filtro));
    }

    @DeleteMapping("/missao/{missaoId}/aventureiro/{aventureiroId}")
    public ResponseEntity<Void> remover(@PathVariable Long missaoId,
                                        @PathVariable Long aventureiroId) {
        participacaoMissaoService.remover(missaoId, aventureiroId);
        return ResponseEntity.noContent().build();
    }

    private ParticipacaoMissao toEntity(ParticipacaoMissaoRequest request) {
        ParticipacaoMissao participacao = new ParticipacaoMissao();
        participacao.setRole(request.getRole());
        participacao.setGoldReward(request.getGoldReward());
        participacao.setMvp(request.getMvp());
        return participacao;
    }

    private ParticipacaoMissaoResponse toResponse(ParticipacaoMissao participacao) {
        ParticipacaoMissaoResponse response = new ParticipacaoMissaoResponse();
        response.setMissaoId(participacao.getMissao().getId());
        response.setAventureiroId(participacao.getAventureiro().getId());
        response.setRole(participacao.getRole());
        response.setGoldReward(participacao.getGoldReward());
        response.setMvp(participacao.isMvp());
        response.setRegisteredAt(participacao.getRegisteredAt());
        return response;
    }
}