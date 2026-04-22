package criaturas.inimigos;

import criaturas.Criatura;
import defesas.Esquiva;
import java.util.Random;

public class Goblin extends Inimigo {

    public Goblin() {
        super("Goblin", 300, 40, new Esquiva(30));
    }

    @Override
    public void fraseApresentacao() {
        System.out.println("Hehehehe! Dinheiro, me dê seu dinheiro!");
    }

    @Override
    public void fraseMorte() {
        System.out.println("Argh... Minhas moedas...");
    }

    @Override
    public void fazAtaque(Criatura alvo) {
        Random rd = new Random();
        int sorteio = rd.nextInt(100);

        if (sorteio < 20) {
            System.out.println(this.getNome() + " tropeçou em uma pedra e perdeu o turno de ataque!");
        } else {
            super.fazAtaque(alvo);
        }
    }
}
