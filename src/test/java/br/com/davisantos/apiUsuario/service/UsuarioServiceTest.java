package br.com.davisantos.apiUsuario.service;

import br.com.davisantos.apiUsuario.entity.Usuario;
import br.com.davisantos.apiUsuario.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do UsuarioService")
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;
    private String cpfValido;
    private String emailValido;

    @BeforeEach
    void setUp() {
        cpfValido = "12345678901";
        emailValido = "davi@email.com";
        usuario = new Usuario("Davi Santos", cpfValido, emailValido);
        usuario.setId(1L);
}


    // TESTES CRIAR USUÁRIO

    @Test
    @DisplayName("Deve criar usuário com sucesso")
    void deveCriarUsuarioComSucesso() {
        // Given
        given(usuarioRepository.existsByCpf(cpfValido)).willReturn(false);
        given(usuarioRepository.save(any(Usuario.class))).willReturn(usuario);

        // When
        Usuario usuarioCriado = usuarioService.criarUsuario(usuario);

        // Then
        assertThat(usuarioCriado).isNotNull();
        assertThat(usuarioCriado.getNomeUsuario()).isEqualTo("Davi Santos");
        assertThat(usuarioCriado.getCpf()).isEqualTo(cpfValido);
        assertThat(usuarioCriado.getEmail()).isEqualTo(emailValido);

        verify(usuarioRepository).existsByCpf(cpfValido);
        verify(usuarioRepository).save(usuario);
    }

    @Test
    @DisplayName("Deve lançar exceção quando CPF já existe")
    void deveLancarExcecaoQuandoCpfJaExiste() {
        // Given
        given(usuarioRepository.existsByCpf(cpfValido)).willReturn(true);

        // When & Then
        assertThatThrownBy(() -> usuarioService.criarUsuario(usuario))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("CPF já cadastrado: " + cpfValido);

        verify(usuarioRepository).existsByCpf(cpfValido);
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    // ========================================
    // TESTES BUSCAR POR CPF
    // ========================================

    @Test
    @DisplayName("Deve buscar usuário por CPF com sucesso")
    void deveBuscarUsuarioPorCpfComSucesso() {
        // Given
        given(usuarioRepository.findByCpf(cpfValido)).willReturn(Optional.of(usuario));

        // When
        Usuario usuarioEncontrado = usuarioService.buscarPorCpf(cpfValido);

        // Then
        assertThat(usuarioEncontrado).isNotNull();
        assertThat(usuarioEncontrado.getCpf()).isEqualTo(cpfValido);

        verify(usuarioRepository).findByCpf(cpfValido);
    }

    @Test
    @DisplayName("Deve lançar exceção quando usuário não for encontrado")
    void deveLancarExcecaoQuandoUsuarioNaoForEncontrado() {
        // Given
        String cpfInexistente = "99999999999";
        given(usuarioRepository.findByCpf(cpfInexistente)).willReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> usuarioService.buscarPorCpf(cpfInexistente))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Usuário não encontrado com CPF: " + cpfInexistente);

        verify(usuarioRepository).findByCpf(cpfInexistente);
    }

    // ========================================
    // TESTES ATUALIZAR EMAIL
    // ========================================

    @Test
    @DisplayName("Deve atualizar email com sucesso")
    void deveAtualizarEmailComSucesso() {
        // Given
        String novoEmail = "novo@email.com";
        Usuario usuarioAtualizado = new Usuario("Davi Santos", cpfValido, novoEmail);
        usuarioAtualizado.setId(1L);

        given(usuarioRepository.findByCpf(cpfValido)).willReturn(Optional.of(usuario));
        given(usuarioRepository.save(any(Usuario.class))).willReturn(usuarioAtualizado);

        // When
        Usuario resultado = usuarioService.atualizarEmail(cpfValido, novoEmail);

        // Then
        assertThat(resultado).isNotNull();
        assertThat(resultado.getEmail()).isEqualTo(novoEmail);

        verify(usuarioRepository).findByCpf(cpfValido);
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar email de usuário inexistente")
    void deveLancarExcecaoAoAtualizarEmailUsuarioInexistente() {
        // Given
        String cpfInexistente = "99999999999";
        String novoEmail = "novo@email.com";
        given(usuarioRepository.findByCpf(cpfInexistente)).willReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> usuarioService.atualizarEmail(cpfInexistente, novoEmail))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Usuário não encontrado com CPF: " + cpfInexistente);

        verify(usuarioRepository).findByCpf(cpfInexistente);
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    // ========================================
    // TESTES DELETAR USUÁRIO
    // ========================================

    @Test
    @DisplayName("Deve deletar usuário com sucesso")
    void deveDeletarUsuarioComSucesso() {
        // Given
        given(usuarioRepository.existsByCpf(cpfValido)).willReturn(true);

        // When & Then
        assertThatCode(() -> usuarioService.deletarUsuario(cpfValido))
                .doesNotThrowAnyException();

        verify(usuarioRepository).existsByCpf(cpfValido);
        verify(usuarioRepository).deleteByCpf(cpfValido);
    }

    @Test
    @DisplayName("Deve lançar exceção ao deletar usuário inexistente")
    void deveLancarExcecaoAoDeletarUsuarioInexistente() {
        // Given
        String cpfInexistente = "99999999999";
        given(usuarioRepository.existsByCpf(cpfInexistente)).willReturn(false);

        // When & Then
        assertThatThrownBy(() -> usuarioService.deletarUsuario(cpfInexistente))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Usuário não encontrado com CPF: " + cpfInexistente);

        verify(usuarioRepository).existsByCpf(cpfInexistente);
        verify(usuarioRepository, never()).deleteByCpf(any());
    }
}
