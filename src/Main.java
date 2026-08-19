void main() {

    Scanner sc = new Scanner(System.in);

    ContaBancaria acc = new ContaBancaria("Robson",500);

    while (true){
        System.out.println("Menu (Digite -1 para sair) \n" +
                "1 - Deposito\n" +
                "2 - Saque\n" +
                "3 - Mudar Limite\n" +
                "4 - Mudar nome\n" +
                "5 - Ver conta");
        int x = sc.nextInt();

        switch (x){
            case 1:
                System.out.println("Quanto quer depositar?");
                double depo = sc.nextDouble();
                acc.deposito(depo);
                break;
            case 2:
                System.out.println("Quanto quer sacar? (O limite é usado automatico)");
                double sa = sc.nextDouble();
                acc.sacar(sa);
                break;
            case 3:
                System.out.println("Quanto você quer de limite?");
                double limite = sc.nextDouble();
                acc.setLimite(limite);
                break;
            case 4:
                System.out.println("Qual nome você gostaria?");
                String novoNome = sc.nextLine();
                acc.setTitular(novoNome);
                sc.close();
                break;
            case 5:
                System.out.println(acc);
            default:
                System.out.println("");
        }
    }
}