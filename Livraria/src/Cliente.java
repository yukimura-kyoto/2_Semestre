public class Cliente {

    private String nome;
    private String UID;
    private int idade;

    public Cliente(String nome, String UID, int idade) {
        this.nome = nome;
        this.UID = UID;
        this.idade = idade;
    }

    public void Comprar(String NomeDoLivro) {
        System.out.println("você comprou " + NomeDoLivro+".");
    }

}
