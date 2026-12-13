package desafio.design.patterns.projeto.repositories;

import desafio.design.patterns.projeto.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, String> {
}
