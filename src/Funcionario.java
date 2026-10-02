public class Funcionario {

    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome; // colocar this
        this.salario = salario; // colocar this
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public void aumentarSalario(double percentual) {
        salario = salario+((salario/100)*percentual); // calculo errado
    }

    public void exibirDados() {
        System.out.println("Nome: " + getNome()); // get nome
        System.out.println("Salário: R$ " + getSalario()); // get salario
    }
}