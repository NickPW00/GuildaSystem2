package com.infnet.guildasystem2.model.aventura;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class MissaoParticipacaoId implements Serializable {

    private Long missionId;
    private Long adventurerId;
}