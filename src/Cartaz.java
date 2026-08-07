public class Cartaz {

    public String titulo;
    public String imagem;
    public String classificacaoDeIdade; // isso vira um Enum depois
    public String dataDeEstreia;
    public String genero; // isso vira um Enum depois
    public int duracao;

    public Cartaz(String titulo, String imagem, String classificacaoDeIdade, String dataDeEstreia, String genero, int duracao) {
        this.titulo = titulo;
        this.imagem = imagem;
        this.classificacaoDeIdade = classificacaoDeIdade;
        this.dataDeEstreia = dataDeEstreia;
        this.genero = genero;
        this.duracao = duracao;
    }
}
