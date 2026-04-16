package com.infnet.guildasystem2.repository.aventura;

import com.infnet.guildasystem2.dto.RankingAventureiroResponse;
import com.infnet.guildasystem2.enums.MissionStatusEnum;
import com.infnet.guildasystem2.model.aventura.MissaoParticipacaoId;
import com.infnet.guildasystem2.model.aventura.ParticipacaoMissao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ParticipacaoMissaoRepository extends JpaRepository<ParticipacaoMissao, MissaoParticipacaoId> {

    boolean existsByMissaoIdAndAventureiroId(Long missaoId, Long aventureiroId);

    List<ParticipacaoMissao> findByMissaoId(Long missaoId);

    List<ParticipacaoMissao> findByAventureiroId(Long aventureiroId);

    @Query("""
        SELECT new com.guildasystem.aventura.dto.RankingAventureiroResponse(
            a.id,
            a.nome,
            COUNT(p),
            COALESCE(SUM(p.goldReward), 0),
            SUM(CASE WHEN p.mvp = true THEN 1 ELSE 0 END)
        )
        FROM ParticipacaoMissao p
        JOIN p.aventureiro a
        WHERE a.organizationId = :organizationId
          AND (:statusMissao IS NULL OR p.missao.status = :statusMissao)
          AND (:dataInicio IS NULL OR p.registeredAt >= :dataInicio)
          AND (:dataFim IS NULL OR p.registeredAt <= :dataFim)
        GROUP BY a.id, a.nome
        ORDER BY COUNT(p) DESC, COALESCE(SUM(p.goldReward), 0) DESC
        """)
    List<RankingAventureiroResponse> gerarRanking(
            @Param("organizationId") Long organizationId,
            @Param("statusMissao") MissionStatusEnum statusMissao,
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim
    );
}