public abstract class Animal {

    private String nome;
    private int felicidade;

    public String getNome() {
        return nome;
    }

    public int getFelicidade() {
        return felicidade;
    }

    public Animal(String nome, int felicidade) {
        this.nome = nome;
        this.felicidade = felicidade;
    }

    public void identificar() {
        System.out.println("Nome: " + nome);
        System.out.println("Felicidade: " + felicidade);
    }

    public abstract void brincar();
}