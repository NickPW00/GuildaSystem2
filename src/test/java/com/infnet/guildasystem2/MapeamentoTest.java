package com.infnet.guildasystem2;

import com.infnet.guildasystem2.model.audit.*;
import com.infnet.guildasystem2.repository.audit.OrganizacaoRepository;
import com.infnet.guildasystem2.repository.audit.RoleRepository;
import com.infnet.guildasystem2.repository.audit.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;
import java.util.Set;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class MapeamentoTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private OrganizacaoRepository organizacaoRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Test
    @DisplayName("Deve persistir um usuário vinculado a uma organização existente e carregar suas roles")
    void devePersistirECarregarDadosDoAudit() {
        Organizacao org = new Organizacao();
        org.setNome("Guilda dos Magos");
        org.setAtivo(true);
        organizacaoRepository.save(org);

        Role adminRole = new Role();
        adminRole.setNome("ADMIN");
        adminRole.setOrganizacao(org);
        roleRepository.save(adminRole);

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome("Aragorn");
        novoUsuario.setEmail("passolargo@terra.com");
        novoUsuario.setSenhaHash("hash123");
        novoUsuario.setOrganizacao(org);
        novoUsuario.setRoles(Set.of(adminRole));
        Usuario salvo = usuarioRepository.save(novoUsuario);

        Optional<Usuario> buscado = usuarioRepository.findById(salvo.getId());

        assertThat(buscado).isPresent();
        assertThat(buscado.get().getNome()).isEqualTo("Aragorn");

        assertThat(buscado.get().getOrganizacao().getNome()).isEqualTo("Guilda dos Magos");

        assertThat(buscado.get().getRoles()).extracting(Role::getNome).contains("ADMIN");
    }
}