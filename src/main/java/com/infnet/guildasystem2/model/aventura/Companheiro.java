package com.infnet.guildasystem2.model.aventura;

import com.infnet.guildasystem2.enums.EspecieEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "companions", schema = "aventura")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Companheiro {

    @Id
    @OneToOne
    @JoinColumn(name = "adventurer_id", nullable = false)
    private Aventureiro aventureiro;

    @Column(nullable = false, length = 120)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EspecieEnum especie;

    @Column(nullable = false)
    private Integer lealdade;
}