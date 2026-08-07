import enums.GeneroFilme;

import java.time.LocalDate;

public class Filme {

    public int id;
    public String nome;
    public GeneroFilme genero; // isso vira um Enum depois
    public double duracao;
    public String idioma; // isso vira um Enum depois
    public String sinopse;
    public String distribuidora;
    public LocalDate dtEstreia;
    public String elenco;

    public Filme(){}

    public Filme(int id, String nome, GeneroFilme genero, double duracao, String idioma, String sinopse, String distribuidora, LocalDate dtEstreia, String elenco) {
        this.id = id;
        this.nome = nome;
        this.genero = genero;
        this.duracao = duracao;
        this.idioma = idioma;
        this.sinopse = sinopse;
        this.distribuidora = distribuidora;
        this.dtEstreia = dtEstreia;
        this.elenco = elenco;
    }
}
