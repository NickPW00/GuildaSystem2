package com.infnet.guildasystem2.repository.audit;

import com.infnet.guildasystem2.model.audit.AuditEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditEntryRepository extends JpaRepository<AuditEntry, Long> {
}
