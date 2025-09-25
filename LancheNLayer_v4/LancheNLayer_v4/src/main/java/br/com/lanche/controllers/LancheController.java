package br.com.lanche.controllers;

import br.com.lanche.facades.LancheFacade;
import br.com.lanche.models.LancheModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/lanches")
public class LancheController {

    private final LancheFacade lancheFacade;

    public LancheController(LancheFacade lancheFacade) {
        this.lancheFacade = lancheFacade;
    }

    @GetMapping("/")
    public ResponseEntity<List<LancheModel>> getLanches() throws IOException {
        List<LancheModel> lanches = this.lancheFacade.buscarTodos();
        return ResponseEntity.ok(lanches);
    }

    @PostMapping("/adicionar")
    public ResponseEntity<LancheModel> novoLanche(@RequestBody LancheModel lanche) throws IOException {
        this.lancheFacade.adicionar(lanche);
        return new ResponseEntity<>(lanche, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LancheModel> buscarLanche(@PathVariable int id) throws IOException {
        LancheModel lanche = this.lancheFacade.buscarPorId(id);
        if (lanche != null) {
            return ResponseEntity.ok(lanche);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<LancheModel> editarLanche(@PathVariable int id, @RequestBody LancheModel lancheAtualizado) throws IOException {
        this.lancheFacade.atualizar(id, lancheAtualizado);
        return ResponseEntity.ok(lancheAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerLanche(@PathVariable int id) throws IOException {
        this.lancheFacade.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/vender/produto/{idProduto}/quantidade/{quantidade}")
    public ResponseEntity<String> vender(@PathVariable int idProduto, @PathVariable int quantidade) throws IOException {
        LancheModel lanche = this.lancheFacade.buscarPorId(idProduto);
        if (lanche == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado.");
        }
        double total = this.lancheFacade.calcularTotal(lanche, quantidade);
        return ResponseEntity.ok("Total da venda: " + total);
    }
}