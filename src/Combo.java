public class Combo {

    public String nome;
    public double preco;
    public String tipo_de_combo; // não sei oq é isso
    public String brindes; // isso vira um Enum depois

    public Combo(String nome, double preco, String tipo_de_combo, String brindes) {
        this.nome = nome;
        this.preco = preco;
        this.tipo_de_combo = tipo_de_combo;
        this.brindes = brindes;
    }
}
