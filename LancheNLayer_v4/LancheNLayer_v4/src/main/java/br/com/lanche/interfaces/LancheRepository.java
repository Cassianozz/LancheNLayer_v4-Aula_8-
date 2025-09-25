package br.com.lanche.interfaces;

import br.com.lanche.models.LancheModel;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public interface LancheRepository {
    public List<LancheModel> buscarTodos();
    public LancheModel buscarPorId(int id);
    public void adicionar(LancheModel lancheModel);
    public void excluir(int id);
    public void atualizar(int id, LancheModel lancheModel);
}
