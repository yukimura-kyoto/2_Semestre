public class Personagem {

    private String nome;
    private int vida; // Vida de 0 a 100
    private int energia; // Energia de 0 a 100
    private int nivel; // sempre começa em 1

    public Personagem(String nome) {
        this.nome = nome;
        this.vida = 100;
        this.energia = 100;
        this.nivel = 1;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getEnergia() {
        return energia;
    }

    public int getNivel() {
        return nivel;
    }

    public void receberDano(int dano){
        vida -= dano;
        if (vida < 0) {
            vida = 0;
        }
    }

    public void descansar(){
        energia+=5;
        if (energia > 100){
            energia=100;
        }
    }

    public void atacar(){
        if (energia < 5){
            System.out.println("Nao pode atacar");
        }else {
            System.out.println("Atacou");
            energia-=5;
        }
    }

    public String getStatus(){
        if (vida > 0){
            return "Vivo";
        }else {
            return "Morto";
        }
    }

    @Override
    public String toString() {
        return "Personagem{" +
                "nome='" + nome + '\'' +
                ", vida=" + vida +
                ", energia=" + energia +
                ", nivel=" + nivel +
                '}';
    }
}
