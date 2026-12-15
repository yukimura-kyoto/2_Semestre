public class Main {

    public static void main(String[] args) {

        CLT clt = new CLT(
                "Carlos",
                "111.111.111-11",
                "1001",
                5000.00,
                800.00
        );

        PJ pj = new PJ(
                "Mariana",
                "222.222.222-22",
                "1002",
                7000.00
        );

        Estagiario estagiario = new Estagiario(
                "João",
                "333.333.333-33",
                "1003",
                1500.00
        );

        Aprendiz aprendiz = new Aprendiz(
                "Lucas",
                "444.444.444-44",
                "1004",
                120,
                8.00
        );

        System.out.println("===== FUNCIONÁRIO CLT =====");
        clt.exibirInformacoes();
        clt.acessarSistema();
        clt.trabalharRemotamente();

        System.out.println();

        System.out.println("===== FUNCIONÁRIO PJ =====");
        pj.exibirInformacoes();
        pj.trabalharRemotamente();

        System.out.println();

        System.out.println("===== ESTAGIÁRIO =====");
        estagiario.exibirInformacoes();
        estagiario.acessarSistema();

        System.out.println();

        System.out.println("===== APRENDIZ =====");
        aprendiz.exibirInformacoes();
    }
}