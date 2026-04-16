package com.infnet.guildasystem2.repository.aventura;


import com.infnet.guildasystem2.dto.AventureiroListagemResponse;
import com.infnet.guildasystem2.dto.UltimaMissaoResponse;
import com.infnet.guildasystem2.model.aventura.Aventureiro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AventureiroRepository extends JpaRepository<Aventureiro, Long> {

    Page<Aventureiro> findByOrganizationId(Long organizationId, Pageable pageable);

    Page<Aventureiro> findByOrganizationIdAndAtivo(Long organizationId, boolean ativo, Pageable pageable);

    boolean existsByIdAndAtivo(Long id, boolean ativo);

    @Query("""
        SELECT new com.guildasystem.aventura.dto.AventureiroListagemResponse(
            a.id, a.nome, a.classe, a.nivel, a.ativo
        )
        FROM Aventureiro a
        WHERE a.organizationId = :organizationId
          AND (:ativo IS NULL OR a.ativo = :ativo)
          AND (:classe IS NULL OR a.classe = :classe)
          AND (:nivelMinimo IS NULL OR a.nivel >= :nivelMinimo)
          AND (:nome IS NULL OR LOWER(a.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
        """)
    Page<AventureiroListagemResponse> buscarComFiltros(
            @Param("organizationId") Long organizationId,
            @Param("ativo") Boolean ativo,
            @Param("classe") com.infnet.guildasystem2.enums.ClasseEnum classe,
            @Param("nivelMinimo") Integer nivelMinimo,
            @Param("nome") String nome,
            Pageable pageable
    );

    @Query("""
        SELECT COUNT(p)
        FROM ParticipacaoMissao p
        WHERE p.aventureiro.id = :aventureiroId
        """)
    Integer contarParticipacoes(@Param("aventureiroId") Long aventureiroId);

    @Query("""
        SELECT new com.guildasystem.aventura.dto.UltimaMissaoResponse(
            p.missao.id,
            p.missao.titulo,
            p.missao.status,
            p.missao.dangerLevel,
            p.registeredAt
        )
        FROM ParticipacaoMissao p
        WHERE p.aventureiro.id = :aventureiroId
        ORDER BY p.registeredAt DESC
        LIMIT 1
        """)
    UltimaMissaoResponse buscarUltimaMissao(@Param("aventureiroId") Long aventureiroId);
}