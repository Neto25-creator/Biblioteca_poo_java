import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> acervo;
    public Biblioteca() {
        this.acervo = new ArrayList<>();
    }

    public Livro adicionar(Livro livro) throws Exception{
        if (livro == null)
            throw new Exception("Livro não pode ser nulo");

        livro.setTitulo(livro.getTitulo().trim());
        if (livro.getTitulo() == null || livro.getTitulo().isEmpty())
            throw new Exception("Título não pode ser em branco");
        
        livro.setAutor(livro.getAutor().trim());
        if (livro.getAutor() == null || livro.getAutor().isEmpty())
            throw new Exception("Autor não pode ser em branco");
        
        int anoAtual = LocalDate.now().getYear();
        if (livro.getAnoPublicacao() < 1900 
                || livro.getAnoPublicacao() > anoAtual)
            throw new Exception("Ano de publicação deve estar entre 1900 e o ano atual");

        if (livro.getNumeroPaginas() <= 0)
            throw new Exception("Número de páginas deve ser maior que zero");
        
        for (Livro livroExistente : acervo){
            if (livroExistente.getTitulo().equalsIgnoreCase(livro.getTitulo()) && livroExistente.getAutor().equalsIgnoreCase(livro.getAutor())){
                throw new Exception ("Livro já cadastrado!");
            }

        }

        
        acervo.add(livro);
        return livro;
    }

    public List<Livro> pesquisar() {
        return acervo;
    }

    public List<Livro> pesquisar(String titulo){
        return pesquisar(titulo, null, null);
    }

    public List<Livro> pesquisar(int anoPublicacao){
        return pesquisar(null,null, anoPublicacao);
    }

    public List<Livro> pesquisar(String titulo, String autor, Integer anoPublicacao) {
        List<Livro> livrosEncontrados = new ArrayList<>();
        for (Livro livro : acervo) {
            boolean tituloConfere = (titulo == null || livro.getTitulo().toLowerCase().contains(titulo.toLowerCase()));
            boolean autorConfere = (titulo == null || livro.getAutor().toLowerCase().contains(autor.toLowerCase()));
            boolean anoConfere = (anoPublicacao == null || livro.getAnoPublicacao() == anoPublicacao);
        if (tituloConfere && autorConfere && anoConfere)
            livrosEncontrados.add(livro);
        }
    return livrosEncontrados;
}

    public void removerLivro(int indice) throws Exception{
        if (indice < 0 || indice >= acervo.size()){
            throw new Exception("Indice Inválido");
        } else{
            acervo.remove(indice);
        }
    }

    public void atualizarLivro(int indice, Livro novoLivro) throws Exception{
        if (indice < 0 || indice >= acervo.size()){
            throw new Exception("O livro precisa estar cadastrado");
        }else{
            Livro livroAtual = acervo.get(indice);
            livroAtual.setTitulo(novoLivro.getTitulo());
            livroAtual.setAutor(novoLivro.getAutor());
            livroAtual.setAnoPublicacao(novoLivro.getAnoPublicacao());
            livroAtual.setNumeroPaginas(novoLivro.getNumeroPaginas());
        }
    }

    public int contarLivros(){
        return acervo.size();
    }

    public List<Livro> pesquisarPorTitulo(String titulo) {
        List<Livro> resultado = new ArrayList<>();
        for (Livro livro : acervo) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                resultado.add(livro);
            }
        }
        return resultado;
    }

    public List<Livro> pesquisarPorAutor(String autor) {
        List<Livro> resultado = new ArrayList<>();
        for (Livro livro : acervo) {
            if (livro.getAutor().equalsIgnoreCase(autor)) {
                resultado.add(livro);
            }
        }
        return resultado;
    }


}