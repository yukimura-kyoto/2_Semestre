package Spo;

public class Musica {

    public String nome;
    public String duracao;
    public String artista;

    public Musica(String nome, String duracao, String artista) {
        this.nome = nome;
        this.duracao = duracao;
        this.artista = artista;
    }

    @Override
    public String toString() {
        return "Musica{" +
                "nome='" + nome + '\'' +
                ", duracao='" + duracao + '\'' +
                ", artista='" + artista + '\'' +
                '}';
    }
}
