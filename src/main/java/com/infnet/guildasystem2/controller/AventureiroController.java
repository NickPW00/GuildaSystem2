package com.infnet.guildasystem2.controller;

import com.infnet.guildasystem2.dto.*;
import com.infnet.guildasystem2.model.aventura.Aventureiro;
import com.infnet.guildasystem2.service.AventureiroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aventura/aventureiros")
@RequiredArgsConstructor
public class AventureiroController {

    private final AventureiroService aventureiroService;

    @PostMapping
    public ResponseEntity<AventureiroResponse> cadastrar(@RequestBody @Valid AventureiroRequest request) {
        Aventureiro aventureiro = toEntity(request);
        Aventureiro salvo = aventureiroService.cadastrar(aventureiro);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(salvo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AventureiroResponse> buscarPorId(@PathVariable Long id) {
        Aventureiro aventureiro = aventureiroService.buscarPorId(id);
        return ResponseEntity.ok(toResponse(aventureiro));
    }

    @GetMapping("/{id}/perfil")
    public ResponseEntity<AventureiroPerfilResponse> buscarPerfil(@PathVariable Long id) {
        return ResponseEntity.ok(aventureiroService.buscarPerfil(id));
    }

    @GetMapping("/organizacao/{organizationId}")
    public ResponseEntity<Page<AventureiroListagemResponse>> buscarComFiltros(
            @PathVariable Long organizationId,
            @ModelAttribute AventureiroFiltroRequest filtro,
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
        return ResponseEntity.ok(aventureiroService.buscarComFiltros(organizationId, filtro, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AventureiroResponse> atualizar(@PathVariable Long id,
                                                         @RequestBody @Valid AventureiroRequest request) {
        Aventureiro dados = toEntity(request);
        Aventureiro atualizado = aventureiroService.atualizar(id, dados);
        return ResponseEntity.ok(toResponse(atualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        aventureiroService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    private Aventureiro toEntity(AventureiroRequest request) {
        Aventureiro aventureiro = new Aventureiro();
        aventureiro.setOrganizationId(request.getOrganizationId());
        aventureiro.setCreatedBy(request.getCreatedBy());
        aventureiro.setNome(request.getNome());
        aventureiro.setClasse(request.getClasse());
        aventureiro.setNivel(request.getNivel());
        return aventureiro;
    }

    private AventureiroResponse toResponse(Aventureiro aventureiro) {
        AventureiroResponse response = new AventureiroResponse();
        response.setId(aventureiro.getId());
        response.setOrganizationId(aventureiro.getOrganizationId());
        response.setCreatedBy(aventureiro.getCreatedBy());
        response.setNome(aventureiro.getNome());
        response.setClasse(aventureiro.getClasse());
        response.setNivel(aventureiro.getNivel());
        response.setAtivo(aventureiro.isAtivo());
        response.setCreatedAt(aventureiro.getCreatedAt());
        response.setUpdatedAt(aventureiro.getUpdatedAt());
        return response;
    }
}