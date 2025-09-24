public final class LivroFisico extends Livro{
    private int numeroExemplares;
    private String dimensoes;
    
    
    public int getNumeroExemplares() {
        return numeroExemplares;
    }
    public void setNumeroExemplares(int numeroExemplares) {
        this.numeroExemplares = numeroExemplares;
    }
    public String getDimensoes() {
        return dimensoes;
    }
    public void setDimensoes(String dimensoes) {
        this.dimensoes = dimensoes;
    }


    @Override
    public String toString() {
        String dadosLivro =  "Titulo=" + this.getTitulo() 
                + ", autor=" + this.getAutor()
                + ", anoPublicacao=" + this.getAnoPublicacao()
                + ", numeroPaginas=" + this.getNumeroPaginas();
        return dadosLivro 
                + ", numeroExemplares=" + getNumeroExemplares()  // acesso via get
                + ", dimensoes=" + dimensoes;                   // acesso direto do atributo
        
        
    
    }
}
