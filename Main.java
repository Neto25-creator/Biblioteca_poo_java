import java.util.List;
import java.util.Scanner;

public class Main {
    private final static Biblioteca biblioteca = new Biblioteca();
    private final static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String menu =
                """
                === Sistema de Gerenciamento de Acervo ===
                Selecione uma opção:
                1 - Listar Todo o Acervo
                2 - Adicionar Novo Livro
                3 - Consultar Livro
                4 - Consultar Livros por Intervalo de Ano
                5 - Modificar Livro Existente
                6 - Excluir Livro
                7 - Contar Total de Livros
                8 - Listar por Ano (Crescente)
                9 - Listar por Ano (Decrescente)
                0 - Sair
                """;
        int opcao;
        do {
            System.out.println(menu);
            opcao = Input.lerInteiro("Sua escolha: ", sc);
            switch (opcao) {
                case 1 -> {
                    exibirAcervoCompleto();
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                }
                case 2 -> {
                    incluirLivro();
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                }
                case 3 -> {
                    procurarLivro();
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                }
                case 4 -> {
                    procurarPorIntervalo();
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                }
                case 5 -> {
                    modificarLivro();
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                }
                case 6 -> {
                    excluirLivro();
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                }
                case 7 -> {
                    contarLivrosTotal();
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                }

                case 8 -> {
                    listarLivrosMaisAntigos();
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                }

                 case 9 -> {
                    listarLivrosMaisNovos();
                    System.out.println("Pressione Enter para continuar");
                    sc.nextLine();
                }

                case 0 -> System.out.println("Encerrando o sistema.");
                default -> System.out.println("Opção Inválida!");
            }
        } while (opcao != 0);
    }

    private static void incluirLivro() {
        String titulo = Input.lerString("Título do livro: ", sc);
        String nomeAutor = Input.lerString("Nome do autor: ", sc);

        int anoPub = Input.lerInteiro("Ano de publicação: ", sc);
        int numPaginas = Input.lerInteiro("Número de páginas: ", sc);

        String tipoLivro = Input.lerString("Livro físico ou digital? (F/D): ", sc);
        Livro novoItem;
        if (tipoLivro.equalsIgnoreCase("F")){
            String dimensoesLivro = Input.lerString("Dimensões: ", sc);
            int exemplares = Input.lerInteiro("Número de exemplares: ", sc);
            novoItem = new LivroFisico(titulo, nomeAutor, anoPub, numPaginas, exemplares, dimensoesLivro);
        } else {
            String tipoArquivo = Input.lerString("Formato do arquivo: ", sc);
            double tamanho = Input.lerDouble("Tamanho do arquivo (MB): ", sc);
            novoItem = new LivroDigital(titulo, nomeAutor, anoPub, numPaginas, tipoArquivo, tamanho);
        }

        try {
            biblioteca.adicionarLivro(novoItem);
            System.out.println("Livro adicionado com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void exibirAcervoCompleto() {
        var acervo = biblioteca.buscarTodos();

        imprimirLista(acervo);
    }

    private static void procurarLivro() {
        String termoPesquisa = Input.lerString("Digite o título para busca: ", sc);
        String buscaPorAutor = Input.lerString("Deseja buscar também por autor? (S/N) ", sc);
        List<Livro> livrosEncontrados;
        if (buscaPorAutor.toLowerCase().charAt(0) == 's'){
            String autor = Input.lerString("Nome do autor: ", sc);
            livrosEncontrados = biblioteca.buscar(termoPesquisa, autor);
        } else {
            livrosEncontrados = biblioteca.buscar(termoPesquisa);
        }
        imprimirLista(livrosEncontrados);
    }

    private static void imprimirLista(List<Livro> lista) {
        if (lista == null || lista.isEmpty())
            System.out.println("Nenhum livro encontrado.");
        else {
            System.out.println("Livros Encontrados:");
            for (int i = 0; i < lista.size(); i++) {
                System.out.println("Livro " + (i + 1) + " (" + lista.get(i).obterTipo() + "): " + lista.get(i));
            }
        }
    }

    private static void excluirLivro() {
        exibirAcervoCompleto();
        int indiceExclusao = Input.lerInteiro("Índice do livro para excluir: ", sc);
        int indice = indiceExclusao - 1;
        try {
            biblioteca.removerLivro(indice);
            System.out.println("Livro removido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void modificarLivro(){
        exibirAcervoCompleto();
        int indiceModificacao = Input.lerInteiro("Índice do livro para atualizar: ", sc);
        int indice = indiceModificacao - 1;
        String tipoLivro = Input.lerString("Atualizar para livro Físico ou Digital? (F/D): ", sc);
        Livro novoLivro;

        String titulo = Input.lerString("Novo título: ", sc);
        String autor = Input.lerString("Novo autor: ", sc);

        int anoPub = Input.lerInteiro("Novo ano de publicação: ", sc);
        int numPaginas = Input.lerInteiro("Novo número de páginas: ", sc);

        if (tipoLivro.equalsIgnoreCase("F")){
            String dimensoes = Input.lerString("Novas dimensões: ", sc);
            int numeroExemplares = Input.lerInteiro("Novo número de exemplares: ", sc);
            novoLivro = new LivroFisico(titulo, autor, anoPub, numPaginas, numeroExemplares, dimensoes);
        } else {
            String formatoArquivo = Input.lerString("Novo formato de arquivo: ", sc);
            double tamanhoArquivo = Input.lerDouble("Novo tamanho de arquivo (MB): ", sc);
            novoLivro = new LivroDigital(titulo, autor, anoPub, numPaginas, formatoArquivo, tamanhoArquivo);
        }
        try {
            biblioteca.atualizar(indice, novoLivro);
            System.out.println("Livro atualizado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void contarLivrosTotal(){
        int total = biblioteca.contarTotal();
        System.out.println("Total de livros cadastrados: " + total);
    }

    private static void procurarPorIntervalo(){
        int anoInicial = Input.lerInteiro("Ano inicial do período: ", sc);
        int anoFinal = Input.lerInteiro("Ano final do período: ", sc);
        List<Livro> livrosFiltrados = biblioteca.filtrarPorPeriodo(anoInicial, anoFinal);
        imprimirLista(livrosFiltrados);
    }

    private static void listarLivrosMaisNovos(){
        List<Livro> livrosOrdenados = biblioteca.listarPorRecencia();
        imprimirLista(livrosOrdenados);
    }

    private static void listarLivrosMaisAntigos(){
         List<Livro> livrosOrdenados = biblioteca.listarPorAntiguidade();
        imprimirLista(livrosOrdenados);
    }
}