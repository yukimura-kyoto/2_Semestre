public class PJ extends Colaboradores
        implements TrabalhoRemoto {

    private double valorContrato;

    public PJ(
            String nome,
            String cpf,
            String matricula,
            double valorContrato) {

        super(nome, cpf, matricula, valorContrato);
        this.valorContrato = valorContrato;
    }

    @Override
    public double calcularRemuneracao() {
        return valorContrato;
    }

    @Override
    public void trabalharRemotamente() {
        System.out.println(getNome() + " está trabalhando remotamente.");
    }

    public double getValorContrato() {
        return valorContrato;
    }

    public void setValorContrato(double valorContrato) {
        this.valorContrato = valorContrato;
    }
}