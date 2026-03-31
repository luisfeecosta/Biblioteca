import br.edu.ifgoiano.controller.BibliotecaController;
import br.edu.ifgoiano.model.Emprestimo;
import br.edu.ifgoiano.model.Livro;
import java.util.List;
import java.util.Scanner;

public class MenuConsole {

    private BibliotecaController controller;
    private Scanner scanner;

    public MenuConsole() {
        this.controller = new BibliotecaController();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        MenuConsole menu = new MenuConsole();
        menu.iniciar();
    }

    public void iniciar() {
        int opcao = -1;

        System.out.println("=== SISTEMA DE GESTAO DE BIBLIOTECA ===");

        while (opcao != 0) {
            exibirMenu();

            try {
                System.out.print("Escolha uma opcao: ");
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opcao invalida! Digite um numero.");
                continue;
            }

            System.out.println();

            switch (opcao) {
                case 1: cadastrarLivro(); break;
                case 2: listarLivrosDisponiveis(); break;
                case 3: realizarEmprestimo(); break;
                case 4: devolverLivro(); break;
                case 5: listarTodosLivros(); break;
                case 6: listarEmprestimos(); break;
                case 7: excluirLivro(); break;
                case 0: System.out.println("Encerrando o sistema. Ate logo!"); break;
                default: System.out.println("Opcao invalida! Tente novamente.");
            }
        }

        scanner.close();
    }

    private void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Cadastrar Livro");
        System.out.println("2. Listar Livros Disponiveis");
        System.out.println("3. Realizar Emprestimo");
        System.out.println("4. Devolver Livro");
        System.out.println("5. Listar Todos os Livros");
        System.out.println("6. Listar Emprestimos Ativos");
        System.out.println("7. Excluir Livro");
        System.out.println("0. Sair");
    }

    private void cadastrarLivro() {
        System.out.println("-- CADASTRAR LIVRO --");
        System.out.print("Titulo do livro: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor do livro: ");
        String autor = scanner.nextLine();
        System.out.println("\n" + controller.cadastrarLivro(titulo, autor));
    }

    private void listarLivrosDisponiveis() {
        System.out.println("-- LIVROS DISPONIVEIS --");
        List<Livro> livros = controller.listarLivrosDisponiveis();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro disponivel no momento.");
        } else {
            for (Livro livro : livros) System.out.println("  " + livro);
            System.out.println("\nTotal: " + livros.size() + " livro(s) disponivel(is).");
        }
    }

    private void realizarEmprestimo() {
        System.out.println("-- REALIZAR EMPRESTIMO --");
        List<Livro> disponiveis = controller.listarLivrosDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("Nao ha livros disponiveis para emprestimo.");
            return;
        }
        System.out.println("Livros disponiveis:");
        for (Livro livro : disponiveis) System.out.println("  " + livro);

        System.out.print("\nID do livro para emprestimo: ");
        int idLivro;
        try {
            idLivro = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("ID invalido! Digite um numero.");
            return;
        }
        System.out.print("Nome do leitor: ");
        String nomeLeitor = scanner.nextLine();
        System.out.println("\n" + controller.realizarEmprestimo(idLivro, nomeLeitor));
    }

    private void devolverLivro() {
        System.out.println("-- DEVOLVER LIVRO --");
        List<Emprestimo> emprestimos = controller.listarEmprestimos();
        if (emprestimos.isEmpty()) {
            System.out.println("Nao ha emprestimos ativos no momento.");
            return;
        }
        System.out.println("Emprestimos ativos:");
        for (Emprestimo emp : emprestimos) System.out.println("  " + emp);

        System.out.print("\nID do livro a ser devolvido: ");
        int idLivro;
        try {
            idLivro = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("ID invalido! Digite um numero.");
            return;
        }
        System.out.println("\n" + controller.devolverLivro(idLivro));
    }

    private void listarTodosLivros() {
        System.out.println("-- TODOS OS LIVROS --");
        List<Livro> livros = controller.listarTodosLivros();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado no sistema.");
        } else {
            for (Livro livro : livros) System.out.println("  " + livro);
            System.out.println("\nTotal: " + livros.size() + " livro(s) cadastrado(s).");
        }
    }

    private void listarEmprestimos() {
        System.out.println("-- EMPRESTIMOS ATIVOS --");
        List<Emprestimo> emprestimos = controller.listarEmprestimos();
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum emprestimo ativo no momento.");
        } else {
            for (Emprestimo emp : emprestimos) System.out.println("  " + emp);
            System.out.println("\nTotal: " + emprestimos.size() + " emprestimo(s) ativo(s).");
        }
    }

    private void excluirLivro() {
        System.out.println("-- EXCLUIR LIVRO --");
        List<Livro> livros = controller.listarTodosLivros();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado para excluir.");
            return;
        }
        System.out.println("Livros cadastrados:");
        for (Livro livro : livros) System.out.println("  " + livro);

        System.out.print("\nID do livro a ser excluido: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("ID invalido! Digite um numero.");
            return;
        }
        System.out.println("\n" + controller.excluirLivro(id));
    }
}
