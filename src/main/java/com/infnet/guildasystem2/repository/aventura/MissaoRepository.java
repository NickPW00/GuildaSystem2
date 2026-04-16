package com.infnet.guildasystem2.repository.aventura;

import com.infnet.guildasystem2.dto.ParticipanteResponse;
import com.infnet.guildasystem2.dto.RelatorioMissaoResponse;
import com.infnet.guildasystem2.enums.DangerLevelEnum;
import com.infnet.guildasystem2.enums.MissionStatusEnum;
import com.infnet.guildasystem2.model.aventura.Missao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MissaoRepository extends JpaRepository<Missao, Long> {

    boolean existsByIdAndOrganizationId(Long id, Long organizationId);

    @Query("""
        SELECT new com.guildasystem.aventura.dto.RelatorioMissaoResponse(
            m.id,
            m.titulo,
            m.status,
            m.dangerLevel,
            COUNT(p),
            COALESCE(SUM(p.goldReward), 0)
        )
        FROM Missao m
        LEFT JOIN ParticipacaoMissao p ON p.missao.id = m.id
        WHERE m.organizationId = :organizationId
          AND (:status IS NULL OR m.status = :status)
          AND (:dangerLevel IS NULL OR m.dangerLevel = :dangerLevel)
          AND (:dataInicio IS NULL OR m.startDate >= :dataInicio)
          AND (:dataFim IS NULL OR m.endDate <= :dataFim)
        GROUP BY m.id, m.titulo, m.status, m.dangerLevel
        """)
    Page<RelatorioMissaoResponse> buscarComFiltros(
            @Param("organizationId") Long organizationId,
            @Param("status") MissionStatusEnum status,
            @Param("dangerLevel") DangerLevelEnum dangerLevel,
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim,
            Pageable pageable
    );

    @Query("""
        SELECT new com.guildasystem.aventura.dto.ParticipanteResponse(
            p.aventureiro.id,
            p.aventureiro.nome,
            p.role,
            p.goldReward,
            p.mvp
        )
        FROM ParticipacaoMissao p
        WHERE p.missao.id = :missaoId
        """)
    List<ParticipanteResponse> buscarParticipantes(@Param("missaoId") Long missaoId);

    @Query("""
        SELECT new com.guildasystem.aventura.dto.RelatorioMissaoResponse(
            m.id,
            m.titulo,
            m.status,
            m.dangerLevel,
            COUNT(p),
            COALESCE(SUM(p.goldReward), 0)
        )
        FROM Missao m
        LEFT JOIN ParticipacaoMissao p ON p.missao.id = m.id
        WHERE m.organizationId = :organizationId
          AND (:dataInicio IS NULL OR m.createdAt >= :dataInicio)
          AND (:dataFim IS NULL OR m.createdAt <= :dataFim)
        GROUP BY m.id, m.titulo, m.status, m.dangerLevel
        """)
    List<RelatorioMissaoResponse> gerarRelatorio(
            @Param("organizationId") Long organizationId,
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim
    );
}