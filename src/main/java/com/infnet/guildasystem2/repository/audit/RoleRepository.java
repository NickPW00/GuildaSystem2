package com.infnet.guildasystem2.repository.audit;

import com.infnet.guildasystem2.model.audit.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
