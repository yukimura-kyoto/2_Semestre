public class Livro {

    private String titulo;
    private String autor;
    private String dataDePublicacao;
    private String categoria;
    private int numPaginas;

    public Livro(String titulo, String autor, String dataDePublicacao,String categoria, int numPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.dataDePublicacao = dataDePublicacao;
        this.categoria = categoria;
        this.numPaginas = numPaginas;
    }

    public void buscarPaginas() {
        System.out.println("Esse livro tem " + numPaginas + " páginas.");
    }
}