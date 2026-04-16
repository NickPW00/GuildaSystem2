package com.infnet.guildasystem2.repository.audit;

import com.infnet.guildasystem2.model.audit.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
