public class Estagiario extends Colaboradores
        implements AcessoSistema {

    private double bolsaAuxilio;

    public Estagiario(
            String nome,
            String cpf,
            String matricula,
            double bolsaAuxilio) {

        super(nome, cpf, matricula, bolsaAuxilio);
        this.bolsaAuxilio = bolsaAuxilio;
    }

    @Override
    public double calcularRemuneracao() {
        return bolsaAuxilio;
    }

    @Override
    public void acessarSistema() {
        System.out.println(getNome() + " acessou o sistema interno.");
    }

    public double getBolsaAuxilio() {
        return bolsaAuxilio;
    }

    public void setBolsaAuxilio(double bolsaAuxilio) {
        this.bolsaAuxilio = bolsaAuxilio;
    }
}