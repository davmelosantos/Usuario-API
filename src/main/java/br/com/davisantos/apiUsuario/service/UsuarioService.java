package br.com.davisantos.apiUsuario.service;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import br.com.davisantos.apiUsuario.entity.Usuario;
import br.com.davisantos.apiUsuario.repository.UsuarioRepository;
import java.util.List;

//Para ser um serviço no Spring/passivel de injeção anotamos com o @Service
@Service
//E aqui colocamos as operações que faremos nossas regras  de negocio
public class UsuarioService {

// e para executar as operações no serviço precisamos do repositorio;
    private UsuarioRepository usuarioRepository;

//injeção utilizando construtor mas poderia ser feito utilizando o @AutoWired;
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    //@Transactional usado para garantir que tudo dentro do escopo seja feito ou tudo é feito commit ou nada é feito rollback;
    @Transactional
    public Usuario criarUsuario(Usuario usuario) {
        if (usuarioRepository.existsByCpf(usuario.getCpf())) {
            throw new RuntimeException("CPF já cadastrado: " + usuario.getCpf());
        }
        return usuarioRepository.save(usuario);
    }

    public Usuario buscarPorCpf(String cpf) {
        return usuarioRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com CPF: " + cpf));
    }

    @Transactional
    public Usuario atualizarEmail(String cpf, String novoEmail) {
        Usuario usuario = buscarPorCpf(cpf);
        usuario.setEmail(novoEmail);
        return usuarioRepository.save(usuario);
    }

    @Transactional
    public void deletarUsuario(String cpf) {
        if (!usuarioRepository.existsByCpf(cpf)) {
            throw new RuntimeException("Usuário não encontrado com CPF: " + cpf);
        }
        usuarioRepository.deleteByCpf(cpf);
    }

}
