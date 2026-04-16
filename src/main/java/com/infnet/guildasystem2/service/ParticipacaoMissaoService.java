package com.infnet.guildasystem2.service;

import com.infnet.guildasystem2.dto.RankingAventureiroResponse;
import com.infnet.guildasystem2.dto.RankingFiltroRequest;
import com.infnet.guildasystem2.model.aventura.Aventureiro;
import com.infnet.guildasystem2.model.aventura.Missao;
import com.infnet.guildasystem2.model.aventura.MissaoParticipacaoId;
import com.infnet.guildasystem2.model.aventura.ParticipacaoMissao;
import com.infnet.guildasystem2.repository.aventura.ParticipacaoMissaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParticipacaoMissaoService {

    private final ParticipacaoMissaoRepository participacaoMissaoRepository;
    private final AventureiroService aventureiroService;
    private final MissaoService missaoService;

    public ParticipacaoMissao registrar(Long missaoId, Long aventureiroId, ParticipacaoMissao participacao) {
        Aventureiro aventureiro = aventureiroService.buscarPorId(aventureiroId);
        Missao missao = missaoService.buscarPorId(missaoId);

        aventureiroService.validarAtivo(aventureiroId);
        missaoService.validarStatusParaParticipacao(missao);
        missaoService.validarMesmaOrganizacao(missao.getOrganizationId(), aventureiro.getOrganizationId());

        if (participacaoMissaoRepository.existsByMissaoIdAndAventureiroId(missaoId, aventureiroId)) {
            throw new IllegalStateException("Aventureiro já está participando desta missão.");
        }

        participacao.setId(new MissaoParticipacaoId(missaoId, aventureiroId));
        participacao.setMissao(missao);
        participacao.setAventureiro(aventureiro);

        return participacaoMissaoRepository.save(participacao);
    }

    public List<ParticipacaoMissao> listarPorMissao(Long missaoId) {
        return participacaoMissaoRepository.findByMissaoId(missaoId);
    }

    public List<ParticipacaoMissao> listarPorAventureiro(Long aventureiroId) {
        return participacaoMissaoRepository.findByAventureiroId(aventureiroId);
    }

    public void remover(Long missaoId, Long aventureiroId) {
        MissaoParticipacaoId id = new MissaoParticipacaoId(missaoId, aventureiroId);
        ParticipacaoMissao existente = participacaoMissaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participação não encontrada."));
        participacaoMissaoRepository.delete(existente);
    }

    public List<RankingAventureiroResponse> gerarRanking(Long organizationId, RankingFiltroRequest filtro) {
        return participacaoMissaoRepository.gerarRanking(
                organizationId,
                filtro.getStatusMissao(),
                filtro.getDataInicio(),
                filtro.getDataFim()
        );
    }
}