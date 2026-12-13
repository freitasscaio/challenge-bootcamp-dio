package desafio.design.patterns.projeto.service;

import desafio.design.patterns.projeto.model.Livro;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "isbn", url = "https://brasilapi.com.br/api")
public interface IsbnService {

    @GetMapping("/isbn/v1/{isbn}")
    Livro buscar(@PathVariable String isbn);

}
