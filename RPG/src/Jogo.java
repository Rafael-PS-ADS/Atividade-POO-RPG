import armas.ArcoEFlecha;
import armas.Arma;
import armas.Espada;
import armas.Faca;
import armas.Pistola;
import criaturas.Jogador;
import criaturas.inimigos.Dragao;
import criaturas.inimigos.Goblin;
import criaturas.inimigos.Inimigo;
import criaturas.inimigos.Orc;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Jogo {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("==========================================");
        System.out.println("        BEM VINDO AO RPG POO v2.0         ");
        System.out.println("==========================================");
        
        System.out.print("Digite o nome do seu Herói: ");
        String nomeHeroi = sc.nextLine();

        System.out.println("\nEscolha sua arma para combates de curta distância:");
        System.out.println("1) Faca (40 Dano, 100% Acerto)");
        System.out.println("2) Espada (70 Dano, 90% Acerto)");
        int opCurta = sc.nextInt();
        while(opCurta != 1 && opCurta != 2) {
            System.out.println("Opção inválida. Digite 1 (Faca) ou 2 (Espada): ");
            opCurta = sc.nextInt();
        }
        Arma armaCurta = (opCurta == 1) ? new Faca() : new Espada();

        System.out.println("\nEscolha sua arma para combates de longa distância:");
        System.out.println("1) Pistola (150 Dano, 50% Acerto, 5 Tiros)");
        System.out.println("2) Arco e Flecha (100 Dano, 65% Acerto, 10 Flechas)");
        int opLonga = sc.nextInt();
        while(opLonga != 1 && opLonga != 2) {
            System.out.println("Opção inválida. Digite 1 (Pistola) ou 2 (Arco e Flecha): ");
            opLonga = sc.nextInt();
        }
        Arma armaLonga = (opLonga == 1) ? new Pistola() : new ArcoEFlecha();

        Jogador jogador = new Jogador(nomeHeroi, armaCurta, armaLonga);

        Inimigo[] inimigosCampanha = {
            new Goblin(),
            new Orc(),
            new Dragao()
        };

        List<Batalha> historicoBatalhas = new ArrayList<>();
        
        System.out.println("\nIniciando a Jornada! Boa sorte, " + jogador.getNome() + ".");

        boolean jogadorMorreu = false;

        for (int i = 0; i < inimigosCampanha.length; i++) {
            Inimigo inimigoAtual = inimigosCampanha[i];
            
            Batalha batalha = new Batalha(jogador, inimigoAtual);
            batalha.iniciar();
            
            historicoBatalhas.add(batalha);

            if (batalha.getVencedor() == jogador) {
                if (i < inimigosCampanha.length - 1) {
                    System.out.println("\nPreparando-se para a próxima etapa...");
                    jogador.restaurarVida();
                } else {
                    System.out.println("\nVOCÊ DERROTOU TODOS OS INIMIGOS E ZEROU A CAMPANHA!");
                }
            } else {
                System.out.println("\nO Herói sucumbiu... Fim de jogo.");
                jogadorMorreu = true;
                break;
            }
        }

        System.out.println("\n=============================================");
        System.out.println("            RELATÓRIO DE COMBATES            ");
        System.out.println("=============================================");
        for (int i = 0; i < historicoBatalhas.size(); i++) {
            Batalha b = historicoBatalhas.get(i);
            Inimigo ini = b.getInimigo();
            String res = (b.getVencedor() == jogador) ? "VITÓRIA" : "DERROTA";
            System.out.println("Batalha " + (i+1) + " (VS " + ini.getNome() + "): " + res);
        }
        
        if (!jogadorMorreu) {
             System.out.println("\nParabéns por salvar o Condado!");
        } else {
             System.out.println("\nGame Over... Tente outra vez.");
        }
    }
}
