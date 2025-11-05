package br.com.biblioteca.service;
import br.com.biblioteca.model.*;
import br.com.biblioteca.repository.InMemoryEmprestimoRepository;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BibliotecaService {
    private final InMemoryEmprestimoRepository repo;
    private final EmailService email;
    private final Relogio relogio;
    public BibliotecaService(InMemoryEmprestimoRepository repo, EmailService email, Relogio relogio) {
        this.repo = repo; this.email = email; this.relogio = relogio;
    }
    public Emprestimo emprestarLivro(Usuario usuario, Livro livro) {
        if (!livro.isDisponivel()) throw new IllegalStateException("Livro indisponível");
        if (usuario.getQuantidadeEmprestimos() >= 3) throw new IllegalArgumentException("Limite de empréstimos atingido");
        livro.emprestar();
        Emprestimo e = new Emprestimo(livro, usuario, relogio.hoje());
        usuario.adicionarEmprestimo(e);
        repo.salvar(e);
        email.enviarNotificacao("Livro emprestado: " + livro.getTitulo());
        return e;
    }
    public void devolverLivro(Emprestimo e) {
        e.registrarDevolucao(relogio.hoje());
        email.enviarNotificacao("Livro devolvido: " + e.getLivro().getTitulo());
    }

    public double calcularMulta(LocalDate dataPrevista, LocalDate dataReal) {
        if (!dataReal.isAfter(dataPrevista)) {
            return 0.0;
        }
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevista, dataReal);
        double valorMultaPorDia = 2.0;
        return diasAtraso * valorMultaPorDia;
    }
}