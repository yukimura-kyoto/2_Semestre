public class Combo {

    private String nome;
    private double preco;
    private String tipo_de_combo; // não sei oq é isso
    private String brindes; // isso vira um Enum depois

    public Combo(){}

    public Combo(String nome, double preco, String tipo_de_combo, String brindes) {
        this.nome = nome;
        this.preco = preco;
        this.tipo_de_combo = tipo_de_combo;
        this.brindes = brindes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTipo_de_combo() {
        return tipo_de_combo;
    }

    public void setTipo_de_combo(String tipo_de_combo) {
        this.tipo_de_combo = tipo_de_combo;
    }

    public String getBrindes() {
        return brindes;
    }

    public void setBrindes(String brindes) {
        this.brindes = brindes;
    }
}
