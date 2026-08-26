public class ContaPessoaJuridica extends Conta {

    ContaPessoaJuridica(){
        setValorTarifa(20.00);
    }

    @Override
    public void sacar(double valor) {
        super.sacar(valor + 1.50);
    }

}
