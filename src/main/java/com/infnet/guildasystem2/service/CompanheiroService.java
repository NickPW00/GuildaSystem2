package com.infnet.guildasystem2.service;

import com.infnet.guildasystem2.model.aventura.Aventureiro;
import com.infnet.guildasystem2.model.aventura.Companheiro;
import com.infnet.guildasystem2.repository.aventura.CompanheiroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompanheiroService {

    private final CompanheiroRepository companheiroRepository;
    private final AventureiroService aventureiroService;

    public Companheiro cadastrar(Long aventureiroId, Companheiro companheiro) {
        Aventureiro aventureiro = aventureiroService.buscarPorId(aventureiroId);

        if (companheiroRepository.existsByAventureiro(aventureiro)) {
            throw new IllegalStateException("Aventureiro já possui um companheiro.");
        }
        if (companheiro.getLealdade() < 0 || companheiro.getLealdade() > 100) {
            throw new IllegalArgumentException("Índice de lealdade deve estar entre 0 e 100.");
        }

        companheiro.setAventureiro(aventureiro);
        return companheiroRepository.save(companheiro);
    }

    public Optional<Companheiro> buscarPorAventureiro(Long aventureiroId) {
        Aventureiro aventureiro = aventureiroService.buscarPorId(aventureiroId);
        return companheiroRepository.findByAventureiro(aventureiro);
    }

    public Companheiro atualizar(Long aventureiroId, Companheiro dados) {
        Aventureiro aventureiro = aventureiroService.buscarPorId(aventureiroId);
        Companheiro existente = companheiroRepository.findByAventureiro(aventureiro)
                .orElseThrow(() -> new RuntimeException("Companheiro não encontrado."));

        if (dados.getLealdade() < 0 || dados.getLealdade() > 100) {
            throw new IllegalArgumentException("Índice de lealdade deve estar entre 0 e 100.");
        }

        existente.setNome(dados.getNome());
        existente.setEspecie(dados.getEspecie());
        existente.setLealdade(dados.getLealdade());
        return companheiroRepository.save(existente);
    }

    public void deletar(Long aventureiroId) {
        Aventureiro aventureiro = aventureiroService.buscarPorId(aventureiroId);
        Companheiro existente = companheiroRepository.findByAventureiro(aventureiro)
                .orElseThrow(() -> new RuntimeException("Companheiro não encontrado."));
        companheiroRepository.delete(existente);
    }
}