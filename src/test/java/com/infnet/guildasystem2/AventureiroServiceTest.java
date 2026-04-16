package com.infnet.guildasystem2;

import com.infnet.guildasystem2.dto.AventureiroFiltroRequest;
import com.infnet.guildasystem2.dto.AventureiroListagemResponse;
import com.infnet.guildasystem2.dto.AventureiroPerfilResponse;
import com.infnet.guildasystem2.enums.ClasseEnum;
import com.infnet.guildasystem2.model.aventura.Aventureiro;
import com.infnet.guildasystem2.repository.aventura.AventureiroRepository;
import com.infnet.guildasystem2.repository.aventura.CompanheiroRepository;
import com.infnet.guildasystem2.service.AventureiroService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AventureiroServiceTest {

    @Mock
    private AventureiroRepository aventureiroRepository;

    @Mock
    private CompanheiroRepository companheiroRepository;

    @InjectMocks
    private AventureiroService aventureiroService;

    private Aventureiro aventureiro;

    @BeforeEach
    void setUp() {
        aventureiro = new Aventureiro();
        aventureiro.setId(1L);
        aventureiro.setOrganizationId(1L);
        aventureiro.setNome("Aragorn");
        aventureiro.setClasse(ClasseEnum.GUERREIRO);
        aventureiro.setNivel(5);
        aventureiro.setAtivo(true);
    }

    @Test
    void deveCadastrarAventureiro() {
        when(aventureiroRepository.save(aventureiro)).thenReturn(aventureiro);
        Aventureiro salvo = aventureiroService.cadastrar(aventureiro);
        assertNotNull(salvo);
        assertEquals("Aragorn", salvo.getNome());
        verify(aventureiroRepository).save(aventureiro);
    }

    @Test
    void deveLancarExcecaoQuandoNivelMenorQueUm() {
        aventureiro.setNivel(0);
        assertThrows(IllegalArgumentException.class, () -> aventureiroService.cadastrar(aventureiro));
        verify(aventureiroRepository, never()).save(any());
    }

    @Test
    void deveBuscarAventureiroPorId() {
        when(aventureiroRepository.findById(1L)).thenReturn(Optional.of(aventureiro));
        Aventureiro encontrado = aventureiroService.buscarPorId(1L);
        assertNotNull(encontrado);
        assertEquals(1L, encontrado.getId());
    }

    @Test
    void deveLancarExcecaoQuandoAventureiroNaoEncontrado() {
        when(aventureiroRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> aventureiroService.buscarPorId(99L));
    }

    @Test
    void deveBuscarComFiltros() {
        AventureiroFiltroRequest filtro = new AventureiroFiltroRequest();
        filtro.setAtivo(true);
        filtro.setClasse(ClasseEnum.GUERREIRO);
        filtro.setNivelMinimo(3);

        PageRequest pageable = PageRequest.of(0, 10);
        AventureiroListagemResponse item = new AventureiroListagemResponse(
                1L, "Aragorn", ClasseEnum.GUERREIRO, 5, true);
        Page<AventureiroListagemResponse> page = new PageImpl<>(List.of(item));

        when(aventureiroRepository.buscarComFiltros(
                1L, true, ClasseEnum.GUERREIRO, 3, null, pageable))
                .thenReturn(page);

        Page<AventureiroListagemResponse> resultado = aventureiroService.buscarComFiltros(1L, filtro, pageable);

        assertEquals(1, resultado.getTotalElements());
        assertEquals("Aragorn", resultado.getContent().get(0).getNome());
    }

    @Test
    void deveBuscarPerfilComCompanheiroEUltimaMissao() {
        when(aventureiroRepository.findById(1L)).thenReturn(Optional.of(aventureiro));
        when(companheiroRepository.findByAventureiro(aventureiro)).thenReturn(Optional.empty());
        when(aventureiroRepository.contarParticipacoes(1L)).thenReturn(3);
        when(aventureiroRepository.buscarUltimaMissao(1L)).thenReturn(null);

        AventureiroPerfilResponse perfil = aventureiroService.buscarPerfil(1L);

        assertNotNull(perfil);
        assertEquals("Aragorn", perfil.getNome());
        assertEquals(3, perfil.getTotalParticipacoes());
        assertNull(perfil.getCompanheiro());
        assertNull(perfil.getUltimaMissao());
    }

    @Test
    void deveBuscarPerfilComTotalParticipacaoZeroQuandoNull() {
        when(aventureiroRepository.findById(1L)).thenReturn(Optional.of(aventureiro));
        when(companheiroRepository.findByAventureiro(aventureiro)).thenReturn(Optional.empty());
        when(aventureiroRepository.contarParticipacoes(1L)).thenReturn(null);
        when(aventureiroRepository.buscarUltimaMissao(1L)).thenReturn(null);

        AventureiroPerfilResponse perfil = aventureiroService.buscarPerfil(1L);

        assertEquals(0, perfil.getTotalParticipacoes());
    }

    @Test
    void deveLancarExcecaoQuandoAventureiroInativo() {
        when(aventureiroRepository.existsByIdAndAtivo(1L, true)).thenReturn(false);
        assertThrows(IllegalStateException.class, () -> aventureiroService.validarAtivo(1L));
    }
}