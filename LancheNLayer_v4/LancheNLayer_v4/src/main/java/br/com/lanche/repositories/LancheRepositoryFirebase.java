package br.com.lanche.repositories;

import br.com.lanche.interfaces.LancheRepository;
import br.com.lanche.models.LancheModel;

import java.util.ArrayList;
import java.util.List;

public class LancheRepositoryFirebase implements LancheRepository {
    private List<LancheModel> lanches = new ArrayList<>();

    public List<LancheModel> buscarTodos() {
        return null;
    }

    public LancheModel buscarPorId(int id) {
        return null;
    }

    public void adicionar(LancheModel lancheModel) {
        // Adicionar no firebase
    }

    public void excluir(int id) {
        // Exlcuir no firabase
    }

    public void atualizar(int id, LancheModel lancheModel) {
        // Firebase
    }
}
