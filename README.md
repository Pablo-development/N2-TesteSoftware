# Trabalho Aula 06 - Teste de Software (Biblioteca)
## Cenário
Sistema de biblioteca com `Livro`, `Usuario`, `Emprestimo`. Regras:
- Um livro não pode ser emprestado se estiver indisponível.
- Um usuário só pode ter até 3 livros emprestados.
- Envio de notificações por e-mail simulado.
- Datas controladas via stub `Relogio`.
## Estrutura
Projeto Maven com JUnit 5, Mockito, JaCoCo e CI via GitHub Actions.
## Execução
```bash
cd java
mvn test
```
## Cobertura
Gerada em `target/site/jacoco/index.html`.
## CI
Executa testes e salva cobertura automaticamente.