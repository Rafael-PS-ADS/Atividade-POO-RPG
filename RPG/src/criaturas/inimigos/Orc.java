package criaturas.inimigos;

import defesas.Escudo;

public class Orc extends Inimigo {

    public Orc() {
        super("Orc", 500, 80, new Escudo(20));
    }

    @Override
    public void fraseApresentacao() {
        System.out.println("Mim esmagar você RAAAAAARGH!");
    }

    @Override
    public void fraseMorte() {
        System.out.println("Mim... derrotado...");
    }
}
