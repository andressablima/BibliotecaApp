import java.util.Scanner;

public class BibliotecaApp {
    private static Biblioteca biblioteca = new Biblioteca();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Sistema de Gerenciamento de Biblioteca ===");
        boolean sair = false;
        while (!sair) {
            mostrarMenu();
            System.out.print("Escolha uma opção: ");
            String opc = sc.nextLine();
            switch (opc) {
                case "1": opcCadastrar(); break;
                case "2": opcEmprestar(); break;
                case "3": opcDevolver(); break;
                case "4": biblioteca.listarLivros(); break;
                case "9": biblioteca.executarTestesDeExcecao(); break;
                case "0": System.out.println("Encerrando..."); sair = true; break;
                default: System.out.println("Opção inválida.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n1 - Cadastrar livro");
        System.out.println("2 - Realizar empréstimo");
        System.out.println("3 - Realizar devolução");
        System.out.println("4 - Listar todos os livros");
        System.out.println("9 - Exceções personalizadas");
        System.out.println("0 - Sair");
    }

    private static void opcCadastrar() {
        try {
            System.out.print("Título: ");
            String titulo = sc.nextLine();
            System.out.print("Autor: ");
            String autor = sc.nextLine();
            System.out.print("Ano de publicação: ");
            int ano = Integer.parseInt(sc.nextLine().trim());
            biblioteca.cadastrarLivro(titulo, autor, ano);
        } catch (LivroInvalidoException e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Ano inválido: digite um número entre 1000 e 2023.");
        }
    }

    private static void opcEmprestar() {
        biblioteca.listarLivros();
        System.out.print("Número do livro para emprestar: ");
        try {
            int i = Integer.parseInt(sc.nextLine().trim()) - 1;
            biblioteca.emprestarLivro(i);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        } catch (LivroIndisponivelException e) {
            System.out.println("Não foi possível emprestar: " + e.getMessage());
        }
    }

    private static void opcDevolver() {
        biblioteca.listarLivros();
        System.out.print("Número do livro para devolver: ");
        try {
            int i = Integer.parseInt(sc.nextLine().trim()) - 1;
            biblioteca.devolverLivro(i);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
    }
}
