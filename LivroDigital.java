public final class LivroDigital extends Livro {
    private String tipoArquivo;
    private double tamanhoEmMB;


    public LivroDigital(String titulo, String autor, int anoPublicacao, int numeroPaginas, String tipoArquivo,
            double tamanhoEmMB) {
        super(titulo, autor, anoPublicacao, numeroPaginas);
        this.tipoArquivo = tipoArquivo;
        this.tamanhoEmMB = tamanhoEmMB;
    }

    @Override
    public String obterTipo() {
        return "Digital";
    }

    public String getTipoArquivo() {
        return tipoArquivo;
    }
    public void setTipoArquivo(String tipoArquivo) {
        this.tipoArquivo = tipoArquivo;
    }
    public double getTamanhoEmMB() {
        return tamanhoEmMB;
    }
    public void setTamanhoEmMB(double tamanhoEmMB) {
        this.tamanhoEmMB = tamanhoEmMB;
    }

    @Override
    public String toString() {
        String infoBase = "Titulo= " + this.getTitulo()
            + ", autor=" + this.getAutor()
            + ", anoPublicacao= " + this.getAnoPublicacao()
            + ", numeroPaginas= " + this.getNumeroPaginas();
        return infoBase
                + ", Formato: " + this.getTipoArquivo()
                + ", Tamanho: " + tamanhoEmMB + "MB";
    }
}