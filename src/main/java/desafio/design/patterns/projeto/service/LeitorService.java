package desafio.design.patterns.projeto.service;

import desafio.design.patterns.projeto.model.Leitor;

import java.util.List;

public interface LeitorService {

    List<Leitor> buscarTodos();

    Leitor buscarPorId(Long id);

    void inserir(Leitor leitor);

    void atualizar(Long id, Leitor leitor);

    void deletar(Long id);

}
