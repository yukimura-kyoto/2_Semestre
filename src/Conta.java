public abstract class Conta {

    private String numero;
    private String agencia;
    private String titular;
    private double saldo;

    private double valorTarifa;

    public Conta(String numero, String agencia, String titular, double valorTarifa) {
        this.numero = numero;
        this.agencia = agencia;
        this.titular = titular;
        this.saldo = 0;
        this.valorTarifa = valorTarifa;
    }

    public Conta() {}

    public void depositar(double valor){

        if (valor<=0){
            System.out.println("Não foi possivel depositar");
        }else{
            saldo+=valor;
        }
    }

    public void sacar(double valor){
        if (valor>saldo){
            System.out.println("Não foi possivel sacar");
        }else{
            saldo-=valor;
        }
    }

    public double exibirSaldo() {
        return saldo;
    }

    public void calcularTarifaMensal(){
        saldo-=valorTarifa;
    }

    public void setValorTarifa(double valorTarifa) {
        this.valorTarifa = valorTarifa;
    }

    // ----------------------------------


    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
}
