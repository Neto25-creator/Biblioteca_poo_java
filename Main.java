import java.util.List;
import java.util.Scanner;

public class Main {
    // Dependências
    private static Biblioteca biblioteca = new Biblioteca();
    private static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        String menu = """
                === Sistema Biblioteca ===
                Escolha uma das opções abaixo:
                1 - Adicionar Livro
                2 - Listar Acervo (+ total de livros)
                3 - Pesquisar Livro
                4 - Remover Livro
                5 - Alterar Livro
                0 - Sair
                """;
        int opcao;
        do {
            System.out.println(menu);
            opcao = Input.scanInt("Digite sua escolha: ", scan);
            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    System.out.println("Pressione Enter para continuar");
                    scan.nextLine();
                    break;
                case 2:
                    listarAcervo();
                    System.out.println("Pressione Enter para continuar");
                    scan.nextLine();
                    break;
                case 3:
                    pesquisarLivro();
                    System.out.println("Pressione Enter para continuar");
                    scan.nextLine();
                    break;
                case 4:
                    removerLivro();
                    System.out.println("Pressione Enter para continuar");
                    scan.nextLine();
                    break;
                case 5:
                    atualizarLivro();
                    System.out.println("Pressione Enter para continuar");
                    scan.nextLine();
                    break;
                case 0:
                    System.out.println("Volte Sempre!!!");
                    break;
                default:
                    System.out.println("Opção Inválida!");
                    break;
            }
        } while (opcao != 0);
    }

    private static void cadastrarLivro() {
        String titulo = Input.scanString("Digite o Título: ", scan);
        String autor = Input.scanString("Digite o Autor: ", scan);
        int anoPublicacao = Input.scanInt("Digite o ano de publicação: ", scan);
        int numeroPaginas = Input.scanInt("Digite o número de páginas: ", scan);
        Livro novoLivro = new Livro(titulo, autor, anoPublicacao, numeroPaginas);
        try {
            biblioteca.adicionar(novoLivro);
            System.out.println("Livro adicionado com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void listarAcervo() {
        var acervo = biblioteca.pesquisar();
        // List<Livro> acervo = biblioteca.pesquisar();
        imprimirLista(acervo);
        System.out.println("Número total de livros: " + biblioteca.contarLivros());
    }

    private static void pesquisarLivro() {
        String opcao = Input.scanString("Você deseja pesquisar por Título ou Autor? (T/A): ", scan).toUpperCase();

        if (opcao.equals("T")) {
            String pesquisaTitulo = Input.scanString("Digite o título do livro que deseja pesquisar: ", scan);
            List<Livro> acervo = biblioteca.pesquisarPorTitulo(pesquisaTitulo); // Método para pesquisar por título
            imprimirLista(acervo);
        } else if (opcao.equals("A")) {
            String pesquisaAutor = Input.scanString("Digite o nome do autor que deseja pesquisar: ", scan);
            List<Livro> acervo = biblioteca.pesquisarPorAutor(pesquisaAutor); // Método para pesquisar por autor
            imprimirLista(acervo);
        } else {
            System.out.println("Opção inválida! Tente novamente.");
        }
    }

    private static void imprimirLista(List<Livro> acervo) {
        if (acervo == null || acervo.isEmpty())
            System.out.println("Nenhum Livro Encontrado");
        else {
            System.out.println("Livros Encrontrados");
            for (int i = 0; i < acervo.size(); i++) {
                System.out.println("Livro " + (i + 1) + ": " + acervo.get(i));
            }
        }
    }

    private static void removerLivro(){
        listarAcervo();
        int númeroLivro = Input.scanInt("Digite o número do livro que deseja remover: ",scan);
        int indice = númeroLivro - 1;
        try {
            biblioteca.removerLivro(indice);
            System.out.println("Livro removido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        }

    private static void atualizarLivro(){
        listarAcervo();
        int numeroLivro = Input.scanInt("Digite o número do livro que deseja atualizar: ",scan);
        int indice = numeroLivro - 1;
        String titulo = Input.scanString("Digite o Título: ", scan);
        String autor = Input.scanString("Digite o Autor: ", scan);
        int anoPublicacao = Input.scanInt("Digite o ano de publicação: ", scan);
        int numeroPaginas = Input.scanInt("Digite o número de páginas: ", scan);
        Livro novoLivro = new Livro(titulo, autor, anoPublicacao, numeroPaginas);
        try{
            biblioteca.atualizarLivro(indice, novoLivro);
        } catch(Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
        public static void contarLivros() {
            int totalLivros = biblioteca.contarLivros();
            System.out.println("Total de livros cadastrados: " + totalLivros);
        }

}