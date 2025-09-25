package br.com.davisantos.apiUsuario.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.davisantos.apiUsuario.entity.Usuario;
import java.util.Optional;

//Minha entidade sempre são interfaces, no caso aqui JPA informando nossa entidade e o tipo do ID;
public interface UsuarioRepository extends JpaRepository <Usuario, Long>{
    Optional<Usuario> findByCpf(String cpf);
    boolean existsByCpf(String cpf);
    void deleteByCpf(String cpf);
}
