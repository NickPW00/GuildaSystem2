package com.infnet.guildasystem2.model.aventura;

import com.infnet.guildasystem2.enums.MissionRoleEnum;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "mission_participations", schema = "aventura")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ParticipacaoMissao {

    @EmbeddedId
    private MissaoParticipacaoId id;

    @ManyToOne
    @MapsId("missionId")
    @JoinColumn(name = "mission_id", nullable = false)
    private Missao missao;

    @ManyToOne
    @MapsId("adventurerId")
    @JoinColumn(name = "adventurer_id", nullable = false)
    private Aventureiro aventureiro;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 50)
    private MissionRoleEnum role;

    @Column(name = "gold_reward", precision = 10, scale = 2)
    private BigDecimal goldReward;

    @Column(nullable = false)
    private boolean mvp = false;

    @CreationTimestamp
    @Column(name = "registered_at", nullable = false, updatable = false)
    private LocalDateTime registeredAt;
}
