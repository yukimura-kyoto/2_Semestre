public class GatoLaser extends Animal {

    public GatoLaser(String nome, int felicidade) {
        super(nome, felicidade);
    }

    @Override
    public void identificar() {
        super.identificar();
        System.out.println("gato laser");
        System.out.println("ele espirrou e soltou laser no teto, agora tem um buraco no hotel");
    }

    @Override
    public void brincar() {
        System.out.println("ele utilizou o laser para caçar uma barata que estava escondida");
    }
}