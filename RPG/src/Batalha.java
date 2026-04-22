import criaturas.Criatura;
import criaturas.Jogador;
import criaturas.inimigos.Inimigo;

public class Batalha {
    private Jogador jogador;
    private Inimigo inimigo;
    private Criatura vencedor;

    public Batalha(Jogador jogador, Inimigo inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
    }

    public void iniciar() {
        System.out.println("\n=============================================");
        System.out.println(" BATALHA: " + jogador.getNome() + " VS " + inimigo.getNome());
        System.out.println("=============================================");
        
        jogador.fraseApresentacao();
        inimigo.fraseApresentacao();

        int cont = 0;
        while (true) {
            cont++;
            System.out.println("\n>> Rodada " + cont);

            jogador.mostraVida();
            inimigo.mostraVida();

            System.out.println("--- Turno do Jogador ---");
            jogador.fazAtaque(inimigo);
            
            if (inimigo.estaVivo()) {
                System.out.println("\n--- Turno do Inimigo ---");
                inimigo.fazAtaque(jogador);
            }

            if (!jogador.estaVivo()) {
                jogador.fraseMorte();
                this.vencedor = inimigo;
                break;
            } else if (!inimigo.estaVivo()) {
                inimigo.fraseMorte();
                this.vencedor = jogador;
                break;
            }
        }
        System.out.println("\n*** O VENCEDOR FOI: " + this.vencedor.getNome() + " ***");
    }

    public Criatura getVencedor() {
        return this.vencedor;
    }

    // Retorna o inimigo desta batalha para ser listado no fim
    public Inimigo getInimigo() {
        return this.inimigo;
    }
}
