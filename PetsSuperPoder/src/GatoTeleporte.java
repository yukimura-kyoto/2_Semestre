public class GatoTeleporte extends Animal {

    public GatoTeleporte(String nome, int felicidade) {
        super(nome, felicidade);
    }

    @Override
    public void identificar() {
        super.identificar();
        System.out.println("gato teleporte");
        System.out.println("Ele teletransportou e sumiu");
    }

    @Override
    public void brincar() {
        System.out.println("ele apareceu em varios locais do hotel enquanto voce procura ele");
    }
}