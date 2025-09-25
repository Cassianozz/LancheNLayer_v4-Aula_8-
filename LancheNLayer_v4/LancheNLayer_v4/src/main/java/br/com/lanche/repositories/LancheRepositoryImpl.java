package br.com.lanche.repositories;

import br.com.lanche.interfaces.LancheRepository;
import br.com.lanche.models.LancheModel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class LancheRepositoryImpl implements LancheRepository {
    private List<LancheModel> lanches = new ArrayList<>();

    public List<LancheModel> buscarTodos() {
        return lanches;
    }

    public LancheModel buscarPorId(int id) {
        return lanches
                .stream()
                .filter(l -> l.getId() == id)
                .findFirst()
                .get();
    }

    public void adicionar(LancheModel lancheModel) {
        this.lanches.add(lancheModel);
    }

    public void excluir(int id) {
        this.lanches.removeIf(l -> l.getId() == id);
    }

    public void atualizar(int id, LancheModel lancheModel) {
        LancheModel lancheModelInMemory = buscarPorId(id);

        lancheModelInMemory.setNome(lancheModel.getNome());
        lancheModelInMemory.setPreco(lancheModel.getPreco());
        lancheModelInMemory.setCaminhoImagem(lancheModel.getCaminhoImagem());
    }
}
