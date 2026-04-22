package criaturas;

import armas.*;
import java.util.Scanner;

public class Jogador extends Criatura {
    private Arma[] armas;

    public Jogador(String nome, Arma armaCurta, Arma armaLonga) {
        super(nome, 1000);
        this.armas = new Arma[] { armaCurta, armaLonga };
    }

    public void restaurarVida() {
        System.out.println("-> " + getNome() + " recarregou suas energias! Sua vida está em 1000 novamente!");
        this.setVida(1000);
    }

    @SuppressWarnings("resource")
    @Override
    public void fazAtaque(Criatura alvo) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha sua arma: ");
        int n = 0;
        for (Arma arma : armas) {
            n++;
            System.out.print(n + ") ");
            arma.descricao();
        }

        int escolha = sc.nextInt();
        while (escolha < 1 || escolha > n) {
            System.out.println("Número inválido, escolha outro:");
            escolha = sc.nextInt();
        }

        armas[escolha - 1].golpe(alvo);
    }

    @Override
    public void fraseApresentacao() {
        System.out.println("Não contava com minha astúcia!");
    }

    @Override
    public void fraseMorte() {
        System.out.println("Eu vou voltar pra te arrazar!");
    }
}
