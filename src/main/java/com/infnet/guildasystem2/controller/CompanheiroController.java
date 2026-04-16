package com.infnet.guildasystem2.controller;

import com.infnet.guildasystem2.dto.CompanheiroRequest;
import com.infnet.guildasystem2.dto.CompanheiroResponse;
import com.infnet.guildasystem2.model.aventura.Companheiro;
import com.infnet.guildasystem2.service.CompanheiroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aventura/aventureiros/{aventureiroId}/companheiro")
@RequiredArgsConstructor
public class CompanheiroController {

    private final CompanheiroService companheiroService;

    @PostMapping
    public ResponseEntity<CompanheiroResponse> cadastrar(@PathVariable Long aventureiroId,
                                                         @RequestBody @Valid CompanheiroRequest request) {
        Companheiro companheiro = toEntity(request);
        Companheiro salvo = companheiroService.cadastrar(aventureiroId, companheiro);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(salvo));
    }

    @GetMapping
    public ResponseEntity<CompanheiroResponse> buscar(@PathVariable Long aventureiroId) {
        return companheiroService.buscarPorAventureiro(aventureiroId)
                .map(c -> ResponseEntity.ok(toResponse(c)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<CompanheiroResponse> atualizar(@PathVariable Long aventureiroId,
                                                         @RequestBody @Valid CompanheiroRequest request) {
        Companheiro dados = toEntity(request);
        Companheiro atualizado = companheiroService.atualizar(aventureiroId, dados);
        return ResponseEntity.ok(toResponse(atualizado));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletar(@PathVariable Long aventureiroId) {
        companheiroService.deletar(aventureiroId);
        return ResponseEntity.noContent().build();
    }

    private Companheiro toEntity(CompanheiroRequest request) {
        Companheiro companheiro = new Companheiro();
        companheiro.setNome(request.getNome());
        companheiro.setEspecie(request.getEspecie());
        companheiro.setLealdade(request.getLealdade());
        return companheiro;
    }

    private CompanheiroResponse toResponse(Companheiro companheiro) {
        CompanheiroResponse response = new CompanheiroResponse();
        response.setNome(companheiro.getNome());
        response.setEspecie(companheiro.getEspecie());
        response.setLealdade(companheiro.getLealdade());
        response.setAventureiroId(companheiro.getAventureiro().getId());
        return response;
    }
}