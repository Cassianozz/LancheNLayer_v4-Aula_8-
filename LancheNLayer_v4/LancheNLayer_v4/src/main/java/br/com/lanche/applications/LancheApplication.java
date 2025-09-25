package br.com.lanche.applications;

import br.com.lanche.interfaces.LancheRepository;
import br.com.lanche.models.LancheModel;
import br.com.lanche.services.LancheService;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class LancheApplication {
    private LancheService lancheService;
    private LancheRepository lancheRepository;

    public LancheApplication(LancheRepository lancheRepository, LancheService lancheService) {
        this.lancheService = lancheService;
        this.lancheRepository = lancheRepository;
    }

    public List<LancheModel> buscarTodos() throws IOException {
        return this.lancheRepository.buscarTodos();
    }

    public LancheModel buscarPorId(int id) throws IOException {
        return this.lancheRepository.buscarPorId(id);
    }

    public void adicionar(LancheModel lancheModel) throws IOException {
        this.lancheRepository.adicionar(lancheModel);
        this.lancheService.salvarImagem(lancheModel);
    }

    public void excluir(int id) throws IOException {
        this.lancheRepository.excluir(id);
    }

    public void atualizar(int id, LancheModel lancheModel) throws IOException {
        this.lancheRepository.atualizar(id, lancheModel);
    }

    public double calcularTotal(LancheModel lancheModel, int quantidade) {
        return lancheModel.calcularLanche(quantidade);
    }
}
