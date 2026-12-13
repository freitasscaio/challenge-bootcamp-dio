package desafio.design.patterns.projeto.service.impl;

import desafio.design.patterns.projeto.model.Leitor;
import desafio.design.patterns.projeto.model.Livro;
import desafio.design.patterns.projeto.repositories.LeitorRepository;
import desafio.design.patterns.projeto.repositories.LivroRepository;
import desafio.design.patterns.projeto.service.IsbnService;
import desafio.design.patterns.projeto.service.LeitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeitorServiceImpl implements LeitorService {

    @Autowired
    private LeitorRepository leitorRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private IsbnService isbnService;

    @Override
    public List<Leitor> buscarTodos() {
        return leitorRepository.findAll();
    }

    @Override
    public Leitor buscarPorId(Long id) {
        Optional<Leitor> leitor = leitorRepository.findById(id);
        return leitor.get();
    }

    @Override
    public void inserir(Leitor leitor) {
        salvarLeitorComIsbn(leitor);
    }

    @Override
    public void atualizar(Long id, Leitor leitor) {
        Optional<Leitor> leitorAtt = leitorRepository.findById(id);
        if(leitorAtt.isPresent()){
            salvarLeitorComIsbn(leitor);
        }
    }

    @Override
    public void deletar(Long id) {
        leitorRepository.deleteById(id);
    }

    private void salvarLeitorComIsbn(Leitor leitor){
        String isbn = leitor.getLivro().getIsbn();
        Livro livro = livroRepository.findById(isbn).orElseGet(() -> {
            Livro novoLivro = isbnService.buscar(isbn);
            livroRepository.save(novoLivro);
            return novoLivro;
        });
        leitor.setLivro(livro);
        leitorRepository.save(leitor);
    }

}
