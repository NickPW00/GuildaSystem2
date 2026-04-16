package com.infnet.guildasystem2.service;

import com.infnet.guildasystem2.dto.*;
import com.infnet.guildasystem2.model.aventura.Aventureiro;
import com.infnet.guildasystem2.repository.aventura.AventureiroRepository;
import com.infnet.guildasystem2.repository.aventura.CompanheiroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AventureiroService {

    private final AventureiroRepository aventureiroRepository;
    private final CompanheiroRepository companheiroRepository;

    public Aventureiro cadastrar(Aventureiro aventureiro) {
        if (aventureiro.getNivel() < 1) {
            throw new IllegalArgumentException("Nível mínimo permitido é 1.");
        }
        return aventureiroRepository.save(aventureiro);
    }

    public Aventureiro buscarPorId(Long id) {
        return aventureiroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aventureiro não encontrado."));
    }

    public Aventureiro atualizar(Long id, Aventureiro dados) {
        Aventureiro existente = buscarPorId(id);
        if (dados.getNivel() < 1) {
            throw new IllegalArgumentException("Nível mínimo permitido é 1.");
        }
        existente.setNome(dados.getNome());
        existente.setClasse(dados.getClasse());
        existente.setNivel(dados.getNivel());
        existente.setAtivo(dados.isAtivo());
        return aventureiroRepository.save(existente);
    }

    public void deletar(Long id) {
        Aventureiro existente = buscarPorId(id);
        aventureiroRepository.delete(existente);
    }

    public void validarAtivo(Long id) {
        if (!aventureiroRepository.existsByIdAndAtivo(id, true)) {
            throw new IllegalStateException("Aventureiro inativo não pode ser associado a missões.");
        }
    }

    public Page<AventureiroListagemResponse> buscarComFiltros(
            Long organizationId,
            AventureiroFiltroRequest filtro,
            Pageable pageable) {
        return aventureiroRepository.buscarComFiltros(
                organizationId,
                filtro.getAtivo(),
                filtro.getClasse(),
                filtro.getNivelMinimo(),
                filtro.getNome(),
                pageable
        );
    }

    public AventureiroPerfilResponse buscarPerfil(Long id) {
        Aventureiro aventureiro = buscarPorId(id);

        CompanheiroResponse companheiroResponse = companheiroRepository
                .findByAventureiro(aventureiro)
                .map(c -> {
                    CompanheiroResponse cr = new CompanheiroResponse();
                    cr.setNome(c.getNome());
                    cr.setEspecie(c.getEspecie());
                    cr.setLealdade(c.getLealdade());
                    cr.setAventureiroId(aventureiro.getId());
                    return cr;
                })
                .orElse(null);

        Integer totalParticipacoes = aventureiroRepository.contarParticipacoes(id);
        UltimaMissaoResponse ultimaMissao = aventureiroRepository.buscarUltimaMissao(id);

        AventureiroPerfilResponse perfil = new AventureiroPerfilResponse();
        perfil.setId(aventureiro.getId());
        perfil.setOrganizationId(aventureiro.getOrganizationId());
        perfil.setNome(aventureiro.getNome());
        perfil.setClasse(aventureiro.getClasse());
        perfil.setNivel(aventureiro.getNivel());
        perfil.setAtivo(aventureiro.isAtivo());
        perfil.setCreatedAt(aventureiro.getCreatedAt());
        perfil.setUpdatedAt(aventureiro.getUpdatedAt());
        perfil.setCompanheiro(companheiroResponse);
        perfil.setTotalParticipacoes(totalParticipacoes != null ? totalParticipacoes : 0);
        perfil.setUltimaMissao(ultimaMissao);
        return perfil;
    }
}