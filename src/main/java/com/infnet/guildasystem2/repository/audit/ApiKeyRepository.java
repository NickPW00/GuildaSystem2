package com.infnet.guildasystem2.repository.audit;

import com.infnet.guildasystem2.model.audit.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApiKeyRepository extends JpaRepository<ApiKey, Long> {
}
