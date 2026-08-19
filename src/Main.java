void main() {
    Personagem p = new Personagem("Robson");

    System.out.println(p);
    p.atacar();

    p.atacar();
    p.receberDano(50);
    p.descansar();

    System.out.println(p);

}