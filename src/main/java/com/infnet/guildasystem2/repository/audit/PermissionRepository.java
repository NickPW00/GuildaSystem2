package com.infnet.guildasystem2.repository.audit;

import com.infnet.guildasystem2.model.audit.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
}
