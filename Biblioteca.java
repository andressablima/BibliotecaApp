import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();

    public void cadastrarLivro(String titulo, String autor, int ano) throws LivroInvalidoException {
        validarLivro(titulo, autor, ano);
        Livro l = new Livro(titulo.trim(), autor.trim(), ano);
        livros.add(l);
        System.out.println("Livro cadastrado com sucesso: " + l.getTitulo());
    }

    private void validarLivro(String titulo, String autor, int ano) throws LivroInvalidoException {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new LivroInvalidoException("Título não pode ser vazio.");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new LivroInvalidoException("Autor não pode ser vazio.");
        }
        if (ano < 1000 || ano > 2023) {
            throw new LivroInvalidoException("Ano de publicação inválido. Deve ser entre 1000 e 2023.");
        }
    }

    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        System.out.println("--- Lista de livros ---");
        for (int i = 0; i < livros.size(); i++) {
            System.out.printf("%d) %s%n", i + 1, livros.get(i).toString());
        }
    }

    public void emprestarLivro(int indice) throws LivroIndisponivelException {
        if (indice < 0 || indice >= livros.size()) {
            System.out.println("Índice inválido. Nenhum livro emprestado.");
            return;
        }
        Livro l = livros.get(indice);
        if (!l.isDisponivel()) {
            throw new LivroIndisponivelException("O livro '" + l.getTitulo() + "' já está emprestado.");
        }
        l.emprestar();
        System.out.println("Empréstimo realizado: " + l.getTitulo());
    }

    public void devolverLivro(int indice) {
        if (indice < 0 || indice >= livros.size()) {
            System.out.println("Índice inválido. Nenhuma devolução realizada.");
            return;
        }
        Livro l = livros.get(indice);
        if (l.isDisponivel()) {
            System.out.println("O livro '" + l.getTitulo() + "' já está disponível.");
            return;
        }
        l.devolver();
        System.out.println("Livro devolvido: " + l.getTitulo());
    }

    public int buscarIndicePorTitulo(String titulo) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getTitulo().equalsIgnoreCase(titulo.trim())) return i;
        }
        return -1;
    }

    public void executarTestesDeExcecao() {
        System.out.println("--- Iniciando testes de exceção ---");

        try {
            System.out.println("Teste 1: título vazio (esperado: LivroInvalidoException)");
            cadastrarLivro("   ", "Autor Ex", 2020);
        } catch (LivroInvalidoException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
            e.printStackTrace(System.out);
        }

        try {
            System.out.println("\nTeste 2: ano inválido (esperado: LivroInvalidoException)");
            cadastrarLivro("Livro X", "Autor Y", 300);
        } catch (LivroInvalidoException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
            e.printStackTrace(System.out);
        }

        try {
            System.out.println("\nTeste 3: emprestar duas vezes (esperado: LivroIndisponivelException)");
            cadastrarLivro("Livro Teste", "Autor Teste", 2010);
            int idx = buscarIndicePorTitulo("Livro Teste");
            emprestarLivro(idx);
            emprestarLivro(idx); 
        } catch (LivroInvalidoException | LivroIndisponivelException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
            e.printStackTrace(System.out);
        }

        System.out.println("--- Fim dos testes de exceção ---");
    }
}
