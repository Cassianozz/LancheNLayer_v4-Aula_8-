package br.com.lanche.facades;

import br.com.lanche.applications.LancheApplication;
import br.com.lanche.models.LancheModel;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
@Component
public class LancheFacade {
    private final LancheApplication lancheApplication;

    public LancheFacade(LancheApplication lancheApplication) {
        this.lancheApplication = lancheApplication;
    }

    public List<LancheModel> buscarTodos() throws IOException {
        return this.lancheApplication.buscarTodos();
    }

    public LancheModel buscarPorId(int id) throws IOException {
        return this.lancheApplication.buscarPorId(id);
    }

    public void adicionar(LancheModel lancheModel) throws IOException {
        this.lancheApplication.adicionar(lancheModel);
    }

    public void excluir(int id) throws IOException {
        this.lancheApplication.excluir(id);
    }

    public void atualizar(int id, LancheModel lancheModel) throws IOException {
        this.lancheApplication.atualizar(id, lancheModel);
    }

    public double calcularTotal(LancheModel lancheModel, int quantidade) {
        return this.lancheApplication.calcularTotal(lancheModel, quantidade);
    }
}
