import Spo.Musica;

void main() {
    Scanner sc = new Scanner(System.in);

    Musica[] musicas = new Musica[3];

    for (int i = 0; i < musicas.length; i++) {

        System.out.println("Qual o nome da musicas?");
        String nome = sc.nextLine();

        System.out.println("Qual a duração da musicas?");
        String duracao = sc.next();

        System.out.println("Qual o artista da musicas?");
        String artista = sc.next();

        sc.nextLine();

        musicas[i] = new Musica(nome,duracao,artista);
    }

    Arrays.sort(musicas, Comparator.comparing(m -> m.nome));

    System.out.println(Arrays.toString(musicas));
}