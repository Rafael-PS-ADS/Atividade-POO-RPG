package defesas;

import java.util.Random;

public class GuardaEvasiva extends Defesa {
    private int chanceEsquiva;
    private int reducao;

    public GuardaEvasiva(int chanceEsquiva, int reducao) {
        this.chanceEsquiva = chanceEsquiva;
        this.reducao = reducao;
    }

    @Override
    public int danoReduzido(int danoOriginal) {
        Random rd = new Random();
        int sorteio = rd.nextInt(100);
        
        // Tenta esquivar primeiro
        if (sorteio < this.chanceEsquiva) {
            System.out.println("-> Defesa Híbrida: Conseguiu esquivar de todo o dano!");
            return 0;
        }
        
        // Se não conseguiu esquivar, bloqueia com o escudo
        System.out.println("-> Defesa Híbrida: Não esquivou, mas o escudo absorveu " + this.reducao + " de dano!");
        if (this.reducao > danoOriginal) {
            return 0;
        }
        return danoOriginal - this.reducao;
    }
}
