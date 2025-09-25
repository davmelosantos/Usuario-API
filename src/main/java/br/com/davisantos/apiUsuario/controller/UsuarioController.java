package br.com.davisantos.apiUsuario.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.davisantos.apiUsuario.entity.Usuario;
import br.com.davisantos.apiUsuario.service.UsuarioService;
import jakarta.validation.Valid;

import java.util.Map;

//@RestController é usada para marcar uma classe como um controlador para APIs RESTful
@RestController
//Requisição da rota;
@RequestMapping("/usuarios")
public class UsuarioController {
//para executar as operações no controller precisamos ter um service
    private UsuarioService usuarioService;

//injeção via contrutor
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<?> criarUsuario(@Valid @RequestBody Usuario usuario) {
        try {
            Usuario usuarioSalvo = usuarioService.criarUsuario(usuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioSalvo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/{cpf}")
    public ResponseEntity<?> buscarUsuario(@PathVariable String cpf) {
        try {
            Usuario usuario = usuarioService.buscarPorCpf(cpf);
            return ResponseEntity.ok(usuario);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("erro", e.getMessage()));
        }
    }

    @PutMapping("/{cpf}")
    public ResponseEntity<?> atualizarEmail(
            @PathVariable String cpf,
            @RequestBody Map<String, String> request) {
        try {
            String novoEmail = request.get("email");
            if (novoEmail == null || novoEmail.trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("erro", "Email é obrigatório"));
            }
            Usuario usuarioAtualizado = usuarioService.atualizarEmail(cpf, novoEmail);
            return ResponseEntity.ok(usuarioAtualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("erro", e.getMessage()));
        }
    }

//Passando o id para deleção, para isso passamos um parametro na rota: @PathVariable
@DeleteMapping("/{cpf}")
public ResponseEntity<?> deletarUsuario(@PathVariable String cpf) {
    try {
        usuarioService.deletarUsuario(cpf);
        return ResponseEntity.ok()
                .body(Map.of("mensagem", "Usuário removido com sucesso"));
    } catch (RuntimeException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro", e.getMessage()));
    }
}
}

