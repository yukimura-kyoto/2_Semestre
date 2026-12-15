public class CaoVoador extends Animal {

    public CaoVoador(String nome, int felicidade) {
        super(nome, felicidade);
    }

    @Override
    public void identificar() {
        super.identificar();
        System.out.println("cao voador");
        System.out.println("ele flutuou em volta de você");
    }

    @Override
    public void brincar() {
        System.out.println(getNome() + " pegou um missel voando pelo ceus");
    }
}