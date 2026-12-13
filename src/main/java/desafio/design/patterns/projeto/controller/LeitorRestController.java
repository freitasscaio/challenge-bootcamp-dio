package desafio.design.patterns.projeto.controller;

import desafio.design.patterns.projeto.model.Leitor;
import desafio.design.patterns.projeto.service.LeitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leitor")
public class LeitorRestController {

    @Autowired
    private LeitorService leitorService;

    @PostMapping
    public ResponseEntity<Leitor> inserir(@RequestBody Leitor leitor){
        leitorService.inserir(leitor);
        return ResponseEntity.status(HttpStatus.CREATED).body(leitor);
    }

    @GetMapping
    public ResponseEntity<List<Leitor>> buscarTodos(){
        return ResponseEntity.status(HttpStatus.OK).body(leitorService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Leitor> buscarPorId(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(leitorService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Leitor> atualizar(@PathVariable Long id, @RequestBody Leitor leitor){
        leitorService.atualizar(id, leitor);
        return ResponseEntity.status(HttpStatus.OK).body(leitor);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletar (@PathVariable Long id){
        leitorService.deletar(id);
        return ResponseEntity.noContent().build();
    }


}
