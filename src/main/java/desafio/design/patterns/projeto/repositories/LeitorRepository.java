package desafio.design.patterns.projeto.repositories;

import desafio.design.patterns.projeto.model.Leitor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeitorRepository extends JpaRepository<Leitor, Long> {
}
