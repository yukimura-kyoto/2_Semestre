import enums.GeneroFilme;

import java.time.LocalDate;

public class Filme {

    private int id;
    private String nome;
    private GeneroFilme genero; // isso vira um Enum depois
    private double duracao;
    private String idioma; // isso vira um Enum depois
    private String sinopse;
    private String distribuidora;
    private LocalDate dtEstreia;
    private String elenco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        if (duracao <0 ){
            System.out.println("Valor Invalido");
        }else {
            this.duracao = duracao;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public GeneroFilme getGenero() {
        return genero;
    }

    public void setGenero(GeneroFilme genero) {
        this.genero = genero;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public String getDistribuidora() {
        return distribuidora;
    }

    public void setDistribuidora(String distribuidora) {
        this.distribuidora = distribuidora;
    }

    public String getElenco() {
        return elenco;
    }

    public void setElenco(String elenco) {
        this.elenco = elenco;
    }

    public LocalDate getDtEstreia() {
        return dtEstreia;
    }

    public void setDtEstreia(LocalDate dtEstreia) {
        this.dtEstreia = dtEstreia;
    }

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
