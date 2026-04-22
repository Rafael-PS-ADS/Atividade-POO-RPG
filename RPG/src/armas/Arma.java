package armas;

import criaturas.Criatura;
import java.util.Random;

public abstract class Arma {
    private String nome;
    private int ataque;
    private int chance;
    private int municao;

    public Arma(String nome, int ataque, int chance, int municao) {
        this.nome = nome;
        this.ataque = ataque;
        this.chance = chance;
        this.municao = municao;
    }

    public void descricao() {
        String textoMunicao = (this.municao == -1) ? "Infinita" : String.valueOf(this.municao);
        System.out.println(this.nome + " - Dano=" +
                           this.ataque + " - Chance=" +
                           this.chance + "% - Municao=" + textoMunicao);
    }

    public void golpe(Criatura alvo) {
        if (this.municao == 0) {
            System.out.println("A arma " + this.nome + " está sem munição e causou nenhum dano!");
            return;
        }

        Random rd = new Random();
        int sorteio = rd.nextInt(100);

        if (sorteio < this.chance) {
            alvo.tomaDano(this.ataque);
            if (this.municao > 0) {
                this.municao--; // Gasta 1 se não for infinita (-1)
            }
        } else {
            System.out.println("Ataque Falhou.");
            if (this.municao > 0) {
                this.municao--;
            }
        }
    }
}
