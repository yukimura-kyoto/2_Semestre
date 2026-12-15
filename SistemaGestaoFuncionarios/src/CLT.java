public class CLT extends Colaboradores
        implements AcessoSistema, TrabalhoRemoto {

    private double beneficios;

    public CLT(
            String nome,
            String cpf,
            String matricula,
            double salario,
            double beneficios) {

        super(nome, cpf, matricula, salario);
        this.beneficios = beneficios;
    }

    @Override
    public double calcularRemuneracao() {
        return getSalario() + beneficios;
    }

    @Override
    public void acessarSistema() {
        System.out.println(getNome() + " acessou o sistema interno.");
    }

    @Override
    public void trabalharRemotamente() {
        System.out.println(getNome() + " está trabalhando remotamente.");
    }

    public double getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(double beneficios) {
        this.beneficios = beneficios;
    }
}