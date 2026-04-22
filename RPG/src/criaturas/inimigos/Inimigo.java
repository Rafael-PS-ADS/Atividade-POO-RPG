package criaturas.inimigos;

import criaturas.Criatura;
import defesas.Defesa;

public abstract class Inimigo extends Criatura {
    private int ataque;
    private Defesa defesa;

    public Inimigo(String nome, int vida, int ataque) {
        super(nome, vida);
        this.ataque = ataque;
        this.defesa = new Defesa();
    }

    public Inimigo(String nome, int vida, int ataque, Defesa defesa) {
        super(nome, vida);
        this.ataque = ataque;
        this.defesa = defesa;
    }

    @Override
    public void fazAtaque(Criatura alvo) {
        alvo.tomaDano(this.ataque);
    }

    @Override
    public void tomaDano(int dano) {
        int danoReduzido = defesa.danoReduzido(dano);
        super.tomaDano(danoReduzido);
    }
}
