package br.com.biblioteca.model;
import java.time.LocalDate;
public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    public Emprestimo(Livro livro, Usuario usuario, LocalDate dataEmprestimo) {
        this.livro = livro; this.usuario = usuario; this.dataEmprestimo = dataEmprestimo;
    }
    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void registrarDevolucao(LocalDate data) { this.dataDevolucao = data; livro.devolver(); }
}