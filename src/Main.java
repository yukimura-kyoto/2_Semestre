import poo.Veiculo;

void main() {
    Veiculo Mate = new Veiculo("Enferrujado", "Chevrolet", "International Harvester Série S");
    Veiculo SX240 = new Veiculo("cinza", "Nissan", "SX240");
    Veiculo Miata = new Veiculo("vermelho","nao lembro","Miata");
    Veiculo F60 = new Veiculo("vermelho", "ferrari","F60");

    System.out.println(Mate.acelerar());
    System.out.println(SX240.acelerar());
    System.out.println(Miata.acelerar());
    System.out.println(F60.acelerar());
}