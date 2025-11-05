package br.com.biblioteca.repository;
import br.com.biblioteca.model.Emprestimo;
import java.util.ArrayList;
import java.util.List;
public class InMemoryEmprestimoRepository {
    private List<Emprestimo> emprestimos = new ArrayList<>();
    public void salvar(Emprestimo e) { emprestimos.add(e); }
    public List<Emprestimo> listar() { return emprestimos; }
}