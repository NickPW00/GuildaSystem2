package com.infnet.guildasystem2.model.aventura;

import com.infnet.guildasystem2.enums.DangerLevelEnum;
import com.infnet.guildasystem2.enums.MissionStatusEnum;
import com.infnet.guildasystem2.model.audit.Organizacao;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "missions", schema = "aventura")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Missao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Enumerated(EnumType.STRING)
    @Column(name = "danger_level", nullable = false, length = 50)
    private DangerLevelEnum dangerLevel;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private MissionStatusEnum status;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;
}