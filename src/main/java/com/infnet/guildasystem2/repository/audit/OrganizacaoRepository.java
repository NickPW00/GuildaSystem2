package com.infnet.guildasystem2.repository.audit;

import com.infnet.guildasystem2.model.audit.Organizacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizacaoRepository extends JpaRepository<Organizacao, Long> {
}
