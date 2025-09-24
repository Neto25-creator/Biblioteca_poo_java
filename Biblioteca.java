import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Biblioteca {
    public static final int ANO_MINIMO_PUBLICACAO = 1900;
    private final List<Livro> colecao;
    public Biblioteca() {
        this.colecao = new ArrayList<>();
    }

    public Livro adicionarLivro(Livro livro) throws Exception{
        if (livro == null)
            throw new Exception("Livro não pode ser nulo");

        for (Livro itemExistente : colecao){
            if (itemExistente.equals(livro)){
                throw new Exception("Livro duplicado! Título, autor e ano de publicação já registrados.");
            }
        }

        livro.setTitulo(livro.getTitulo().trim());
        if (livro.getTitulo() == null || livro.getTitulo().isEmpty())
            throw new Exception("Título não pode ser em branco");

        livro.setAutor(livro.getAutor().trim());
        if (livro.getAutor() == null || livro.getAutor().isEmpty())
            throw new Exception("Autor não pode ser em branco");

        int anoAtual = LocalDate.now().getYear();
        if (livro.getAnoPublicacao() < ANO_MINIMO_PUBLICACAO
                || livro.getAnoPublicacao() > anoAtual)
            throw new Exception("Ano de publicação deve estar entre " + ANO_MINIMO_PUBLICACAO + " e o ano atual");

        if (livro.getNumeroPaginas() <= 0)
            throw new Exception("Número de páginas deve ser maior que zero");

        colecao.add(livro);
        return livro;
    }

    public List<Livro> buscarTodos() {
        return colecao;
    }

    public List<Livro> buscar(String titulo){
        return buscar(titulo, null);
    }

    public List<Livro> buscar(String titulo, String autor) {
        List<Livro> livrosEncontrados = new ArrayList<>();
        for (Livro livro : colecao) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())){
                if (autor == null ||
                        livro.getAutor().toLowerCase().contains(autor.toLowerCase()))
                    livrosEncontrados.add(livro);
            }
        }
        return livrosEncontrados;
    }

    public List<Livro> filtrarPorPeriodo(int anoInicio, int anoFim){
        List<Livro> livrosFiltrados = new ArrayList<>();
        for (Livro livro : colecao){
            if (livro.getAnoPublicacao() >= anoInicio && livro.getAnoPublicacao() <= anoFim){
                livrosFiltrados.add(livro);
            }
        }
        return livrosFiltrados;
    }

    public List<Livro> listarPorRecencia(){
        List<Livro> listaOrdenada = new ArrayList<>(colecao);
        listaOrdenada.sort(Comparator.comparingInt(Livro::getAnoPublicacao).reversed());
        return listaOrdenada;
    }

    public List<Livro> listarPorAntiguidade(){
        List<Livro> listaOrdenada = new ArrayList<>(colecao);
        Collections.sort(listaOrdenada, Comparator.comparingInt(Livro::getAnoPublicacao));
        return listaOrdenada;
    }

    public void removerLivro(int indice) throws Exception{
        if (indice < 0 || indice >= colecao.size()){
            throw new Exception("Índice inválido");
        } else{
            colecao.remove(indice);
        }
    }

    public void atualizar(int indice, Livro novoLivro) throws Exception{
        if (indice < 0 || indice >= colecao.size()){
            throw new Exception("O livro precisa estar cadastrado! ");
        }
        for (int i = 0; i < colecao.size(); i++) {
            if (i != indice && colecao.get(i).equals(novoLivro)) {
                throw new Exception("Livro duplicado! Título, autor e ano de publicação já registrados.");
            }
        }
        colecao.set(indice, novoLivro);
    }

    public int contarTotal(){
        return colecao.size();
    }
}