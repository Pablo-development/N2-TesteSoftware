package br.com.biblioteca.service;
import br.com.biblioteca.model.*;
import br.com.biblioteca.repository.InMemoryEmprestimoRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class BibliotecaServiceTest {
    @Mock EmailService emailService;
    @Mock Relogio relogio;
    InMemoryEmprestimoRepository repo;
    BibliotecaService service;
    Usuario usuario;
    Livro livro;
    @BeforeEach
    void setUp() {
        repo = new InMemoryEmprestimoRepository();
        usuario = new Usuario("Ana", "123");
        livro = new Livro("Java Avançado", "Pablo");
        service = new BibliotecaService(repo, emailService, relogio);
    }
    @Test
    void deveEmprestarLivroDisponivel() {
        Emprestimo e = service.emprestarLivro(usuario, livro);
        assertFalse(livro.isDisponivel());
        assertEquals(1, repo.listar().size());
        verify(emailService).enviarNotificacao(contains("emprestado"));
    }
    @Test
    void deveLancarExcecaoQuandoLivroIndisponivel() {
        livro.emprestar();
        assertThrows(IllegalStateException.class, () -> service.emprestarLivro(usuario, livro));
    }
    @Test
    void deveLancarExcecaoQuandoUsuarioAtingeLimite() {
        for (int i = 0; i < 3; i++) usuario.adicionarEmprestimo(mock(Emprestimo.class));
        assertThrows(IllegalArgumentException.class, () -> service.emprestarLivro(usuario, livro));
    }
    @ParameterizedTest
    @CsvSource({"1,true", "2,false"})
    void testeParametrizadoDisponibilidade(int qtd, boolean esperado) {
        for (int i = 0; i < qtd - 1; i++) livro.emprestar();
        assertEquals(esperado, livro.isDisponivel());
    }
    @ParameterizedTest
    @CsvSource({
            "2024-05-01,2024-05-01,0",
            "2024-05-01,2024-05-03,4",
            "2024-05-01,2024-05-06,10"
    })
    void calcularMulta_DeveRetornarValorCorreto(String prevista, String real, double esperado) {
        double multa = service.calcularMulta(LocalDate.parse(prevista), LocalDate.parse(real));
        assertEquals(esperado, multa);
    }

    @Test
    void deveDevolverLivroEAvisar() {
        Emprestimo e = service.emprestarLivro(usuario, livro);
        service.devolverLivro(e);
        assertTrue(livro.isDisponivel());
        verify(emailService).enviarNotificacao(contains("devolvido"));
    }
    @Test
    void testePerformance() {
        assertTimeoutPreemptively(java.time.Duration.ofMillis(200), () -> {
            service.emprestarLivro(usuario, livro);
        });
    }
    @Test
    void deveRetornarTituloEAutorCorretos() {
        Livro livro = new Livro("Clean Code", "Robert Martin");
        assertEquals("Clean Code", livro.getTitulo());
        assertEquals("Robert Martin", livro.getAutor());
    }

    @Test
    void deveEmprestarLivroQuandoDisponivel() {
        Livro livro = new Livro("Java Efetivo", "Joshua Bloch");
        livro.emprestar();
        assertFalse(livro.isDisponivel());
    }

    @Test
    void deveLancarExcecaoAoEmprestarLivroIndisponivel() {
        Livro livro = new Livro("Refactoring", "Martin Fowler");
        livro.emprestar(); // primeira vez, tudo bem
        assertThrows(IllegalStateException.class, livro::emprestar);
    }
}