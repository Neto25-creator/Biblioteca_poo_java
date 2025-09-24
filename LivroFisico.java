public final class LivroFisico extends Livro{
    private int quantidadeExemplares;
    private String formatoDimensao;

    public LivroFisico(){

    }
    public LivroFisico(String titulo, String autor, int anoPublicacao, int numeroPaginas, int quantidadeExemplares, String formatoDimensao) {
        super(titulo, autor, anoPublicacao, numeroPaginas);
        this.formatoDimensao = formatoDimensao;
        this.quantidadeExemplares = quantidadeExemplares;
    }

    @Override
    public String obterTipo(){
        return "Físico";
    }

    public int getQuantidadeExemplares() {
        return quantidadeExemplares;
    }
    public void setQuantidadeExemplares(int quantidadeExemplares) {
        this.quantidadeExemplares = quantidadeExemplares;
    }
    public String getFormatoDimensao() {
        return formatoDimensao;
    }
    public void setFormatoDimensao(String formatoDimensao) {
        this.formatoDimensao = formatoDimensao;
    }

    @Override
    public String toString() {
        String infoBase = "Titulo= " + this.getTitulo()
            + ", autor=" + this.getAutor()
            + ", anoPublicacao= " + this.getAnoPublicacao()
            + ", numeroPaginas= " + this.getNumeroPaginas();
        return infoBase
                + ", Exemplares: " + this.getQuantidadeExemplares()
                + ", Dimensões: " + formatoDimensao;
    }
}