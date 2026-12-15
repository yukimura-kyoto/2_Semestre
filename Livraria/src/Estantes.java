public class Estantes {

    private int numeroDaEstante;
    private String categoria;
    private int quantidadeDeLivros;

    public Estantes(int quantidadeDeLivros, String categoria, int numeroDaEstante) {
        this.quantidadeDeLivros = quantidadeDeLivros;
        this.categoria = categoria;
        this.numeroDaEstante = numeroDaEstante;
    }

    public void checarEstante() {
        System.out.println("Estante: " + numeroDaEstante);
        System.out.println("Categoria: " + categoria);
        System.out.println("Quantidade de livros: " + quantidadeDeLivros);
    }
}