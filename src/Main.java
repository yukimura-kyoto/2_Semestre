void main() {

    Scanner sc = new Scanner(System.in);

    List<Pessoa> cache = new ArrayList<>();
    List<Pessoa> banco = new ArrayList<>();

    banco.add(new Pessoa(1,"Eduardo",20));
    banco.add(new Pessoa(2,"Santos",1));
    banco.add(new Pessoa(3,"Nicolas",23));
    banco.add(new Pessoa(4,"Final",98));
    banco.add(new Pessoa(5,"Barbosa",67));

    while (true) {
        System.out.println("Oq q tu quer parça\n" +
                "1 - Verificar no Cache/Banco\n" +
                "2 - Verificar Cache");
        int i = sc.nextInt();
        switch (i){
            case 1:

                System.out.println("Digite um ID");
                int id = sc.nextInt();

                Pessoa encontrada = null;

                // Verifica no cache
                for (Pessoa pessoa : cache){
                    if (pessoa.getId() == id){
                        System.out.println("Pessoa existe no cache");
                        encontrada = pessoa;
                        break;
                    }
                }

                if (encontrada != null){
                    System.out.println("Encontrado no cache");
                    break;
                }

                // Verifica no Banco
                for (Pessoa pessoa : banco){
                    if (pessoa.getId() == id){
                        System.out.println("Pessoa existe no banco");

                        if (cache.size()>=10){
                            cache.remove(0);
                        }

                        cache.add(pessoa);
                        System.out.println(pessoa.getNome()+" Adicionada no cache");
                        break;
                    }
                    encontrada = pessoa;
                }
                if (encontrada != null){
                    System.out.println("Encontrado no cache");
                    break;
                }
                break;
            case 2:
                System.out.println(cache);
            default:
        }
    }
}