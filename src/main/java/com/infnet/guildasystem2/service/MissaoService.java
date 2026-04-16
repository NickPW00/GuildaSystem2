package com.infnet.guildasystem2.service;

import com.infnet.guildasystem2.dto.MissaoDetalheResponse;
import com.infnet.guildasystem2.dto.ParticipanteResponse;
import com.infnet.guildasystem2.dto.RelatorioMissaoFiltroRequest;
import com.infnet.guildasystem2.dto.RelatorioMissaoResponse;
import com.infnet.guildasystem2.enums.DangerLevelEnum;
import com.infnet.guildasystem2.enums.MissionStatusEnum;
import com.infnet.guildasystem2.model.aventura.Missao;
import com.infnet.guildasystem2.repository.aventura.MissaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MissaoService {

    private final MissaoRepository missaoRepository;

    public Missao cadastrar(Missao missao) {
        missao.setStatus(MissionStatusEnum.PLANEJADA);
        return missaoRepository.save(missao);
    }

    public Missao buscarPorId(Long id) {
        return missaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Missão não encontrada."));
    }

    public Missao atualizar(Long id, Missao dados) {
        Missao existente = buscarPorId(id);
        existente.setTitulo(dados.getTitulo());
        existente.setDangerLevel(dados.getDangerLevel());
        existente.setStatus(dados.getStatus());
        existente.setStartDate(dados.getStartDate());
        existente.setEndDate(dados.getEndDate());
        return missaoRepository.save(existente);
    }

    public void deletar(Long id) {
        Missao existente = buscarPorId(id);
        missaoRepository.delete(existente);
    }

    public void validarStatusParaParticipacao(Missao missao) {
        if (missao.getStatus() != MissionStatusEnum.PLANEJADA &&
                missao.getStatus() != MissionStatusEnum.EM_ANDAMENTO) {
            throw new IllegalStateException("Missão não está em estado compatível para aceitar participantes.");
        }
    }

    public void validarMesmaOrganizacao(Long missaoOrganizationId, Long aventureiroOrganizationId) {
        if (!missaoOrganizationId.equals(aventureiroOrganizationId)) {
            throw new IllegalStateException("Aventureiro e missão pertencem a organizações diferentes.");
        }
    }

    public Page<RelatorioMissaoResponse> buscarComFiltros(
            Long organizationId,
            MissionStatusEnum status,
            DangerLevelEnum dangerLevel,
            LocalDate dataInicio,
            LocalDate dataFim,
            Pageable pageable) {
        return missaoRepository.buscarComFiltros(
                organizationId,
                status,
                dangerLevel,
                dataInicio,
                dataFim,
                pageable
        );
    }

    public MissaoDetalheResponse buscarDetalhe(Long id) {
        Missao missao = buscarPorId(id);

        List<ParticipanteResponse> participantes = missaoRepository.buscarParticipantes(id);

        MissaoDetalheResponse detalhe = new MissaoDetalheResponse();
        detalhe.setId(missao.getId());
        detalhe.setOrganizationId(missao.getOrganizationId());
        detalhe.setTitulo(missao.getTitulo());
        detalhe.setDangerLevel(missao.getDangerLevel());
        detalhe.setStatus(missao.getStatus());
        detalhe.setCreatedAt(missao.getCreatedAt());
        detalhe.setStartDate(missao.getStartDate());
        detalhe.setEndDate(missao.getEndDate());
        detalhe.setParticipantes(participantes);
        return detalhe;
    }

    public List<RelatorioMissaoResponse> gerarRelatorio(
            Long organizationId,
            RelatorioMissaoFiltroRequest filtro) {
        return missaoRepository.gerarRelatorio(
                organizationId,
                filtro.getDataInicio(),
                filtro.getDataFim()
        );
    }
}