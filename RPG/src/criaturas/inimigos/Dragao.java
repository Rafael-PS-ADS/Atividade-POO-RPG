package criaturas.inimigos;

import defesas.GuardaEvasiva;

public class Dragao extends Inimigo {

    public Dragao() {
        super("Dragão Ancião", 800, 120, new GuardaEvasiva(15, 30));
    }

    @Override
    public void fraseApresentacao() {
        System.out.println("Meros mortais não deveriam pisar aqui. Queimem!");
    }

    @Override
    public void fraseMorte() {
        System.out.println("ROOOOOOAR!!!! Impossível... um mortal...");
    }
}
