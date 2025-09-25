package br.com.davisantos.apiUsuario;

import br.com.davisantos.apiUsuario.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiUsuarioApplicationTests {
//chamar o endpoint de criação de Usuario com @autowired
    @Autowired
    private WebTestClient webTestClient;

	@Test
	void testCreateUsuarioSucess() {
        var usuario = new Usuario("Davi", "11122233344", "davi.melo@gmail.com");

        webTestClient
                .post()
                .uri("/usuarios")
                .bodyValue(usuario)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$").isArray()
                .jsonPath("$.length()").isEqualTo(1)
                .jsonPath("$[0].nomeUsuario").isEqualTo(usuario.getNomeUsuario())
                .jsonPath("$[0].cpf").isEqualTo(usuario.getCpf())
                .jsonPath("$[0].email").isEqualTo(usuario.getEmail());
	}

    @Test
    void testCreateUsuarioFailure() {
        webTestClient
        .post()
        .uri("/usuarios")
        .bodyValue(
            new Usuario("", "", "")
        ).exchange()
        .expectStatus().isBadRequest();
    }

}
