


package br.com.biblioteca.model;
public class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel = true;
    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isDisponivel() { return disponivel; }
    public void emprestar() { if (!disponivel) throw new IllegalStateException("Livro indisponível"); disponivel = false; }
    public void devolver() { disponivel = true; }
}