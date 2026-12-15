public class ContaBancaria  {

    private String titular;
    private double saldo;
    private double limite;

    public ContaBancaria(String titular, int limite) {
        this.titular = titular;
        this.saldo = 0;
        this.limite = limite;
    }

    public void deposito(double valor){
        if (valor >0){
            saldo+=valor;
        }
    }

    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("saque realizado");
        } else if (valor <= saldo + limite) {
            double valorDoLimite = valor - saldo;
            saldo = 0;
            limite -= valorDoLimite;
            System.out.println("Foi utilizado R$ " + valorDoLimite + " do limite.");
        } else {
            System.out.println("Você não tem dinheiro");
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return "ContaBancaria{" +
                "titular='" + titular + '\'' +
                ", saldo=" + saldo +
                ", limite=" + limite +
                '}';
    }
}
