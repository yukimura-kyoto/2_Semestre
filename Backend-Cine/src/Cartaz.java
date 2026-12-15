public class Cartaz {

    private String titulo;
    private String imagem;
    private String classificacaoDeIdade; // isso vira um Enum depois
    private String dataDeEstreia;
    private String genero; // isso vira um Enum depois
    private int duracao;

    public Cartaz(){}

    public Cartaz(String titulo, String imagem, String classificacaoDeIdade, String dataDeEstreia, String genero, int duracao) {
        this.titulo = titulo;
        this.imagem = imagem;
        this.classificacaoDeIdade = classificacaoDeIdade;
        this.dataDeEstreia = dataDeEstreia;
        this.genero = genero;
        this.duracao = duracao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getClassificacaoDeIdade() {
        return classificacaoDeIdade;
    }

    public void setClassificacaoDeIdade(String classificacaoDeIdade) {
        this.classificacaoDeIdade = classificacaoDeIdade;
    }

    public String getDataDeEstreia() {
        return dataDeEstreia;
    }

    public void setDataDeEstreia(String dataDeEstreia) {
        this.dataDeEstreia = dataDeEstreia;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }
}
