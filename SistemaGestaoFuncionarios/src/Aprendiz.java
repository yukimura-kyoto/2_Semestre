public class Aprendiz extends Colaboradores {

    private double horasTrabalhadas;
    private double valorHora;

    public Aprendiz(
            String nome,
            String cpf,
            String matricula,
            double horasTrabalhadas,
            double valorHora) {

        super(nome, cpf, matricula, 0);
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularRemuneracao() {
        return horasTrabalhadas * valorHora;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }
}