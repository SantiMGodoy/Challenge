package challenge.topicos.respository;

import challenge.topicos.models.Topico;
import challenge.topicos.models.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ITopicoRepository extends JpaRepository<Topico, Long> {

    Optional<Topico> findByIdAndAutor(Long id, UserEntity autor);
}
