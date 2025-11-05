package br.com.biblioteca.model;
import java.util.ArrayList;
import java.util.List;
public class Usuario {
    private String nome;
    private String cpf;
    private List<Emprestimo> emprestimos = new ArrayList<>();
    public Usuario(String nome, String cpf) { this.nome = nome; this.cpf = cpf; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public List<Emprestimo> getEmprestimos() { return emprestimos; }
    public void adicionarEmprestimo(Emprestimo e) { emprestimos.add(e); }
    public int getQuantidadeEmprestimos() { return emprestimos.size(); }
}