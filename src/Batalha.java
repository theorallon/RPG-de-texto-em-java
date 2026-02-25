import java.util.Scanner;

public class Batalha {

    private Heroi heroi;
    private Monstro monstro;
    private Scanner scanner;

    public Batalha(Heroi heroi, Monstro monstro, Scanner scanner) {
        this.heroi = heroi;
        this.monstro = monstro;
        this.scanner = scanner;
    }

    /**
     * Controla o loop principal da batalha
     * @return true se o herói venceu, false se perdeu
     */
    public boolean iniciar() {

        exibirCabecalhoBatalha();

        int turno = 1;

        while (heroi.estaVivo() && monstro.estaVivo()) {

            System.out.println("\n----------- TURNO " + turno + " -----------");

            exibirStatusBatalha();

            turnoHeroi();

            if (monstro.estaVivo()) {
                turnoMonstro();
            }

            turno++;
        }

        return resolverFinal();
    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================

    private void turnoHeroi() {

        System.out.println("\nO que " + heroi.getNome() + " faz?");
        System.out.println("[1] Atacar");
        System.out.println("[2] Usar Poção (" + heroi.getPocoes() + " restantes)");
        System.out.println("[3] Usar Item do Inventário"); // novo
        System.out.print("Escolha: ");

        int escolha = lerEscolha();

        switch (escolha) {

            case 1:
                int dano = heroi.atacar();
                System.out.println("⚔️ " + heroi.getNome() + " atacou por " + dano + "!");
                monstro.receberDano(dano);
                break;

            case 2:
                heroi.usarPocao();
                break;

            case 3: // novo
                heroi.listarInventario();
                System.out.print("Qual item deseja usar? ");
                int indice = lerEscolha() - 1; // lista começa no 0
                heroi.usarItem(indice);
                break;

            default:
                System.out.println("❓ Opção inválida — turno perdido!");
        }
    }

    private void turnoMonstro() {

        int dano = monstro.atacar();
        System.out.println("👹 " + monstro.getNome() + " atacou por " + dano + "!");
        heroi.receberDano(dano);
    }

    private boolean resolverFinal() {

        System.out.println("\n--------------------------------");

        if (heroi.estaVivo()) {
            System.out.println("🎉 VITÓRIA!");
            System.out.println("Você derrotou " + monstro.getNome() + "!");
            heroi.ganharXp(monstro.getXpRecompensa());
            return true;
        } else {
            System.out.println("💀 DERROTA!");
            System.out.println(heroi.getNome() + " foi derrotado...");
            return false;
        }
    }

    private void exibirCabecalhoBatalha() {

        System.out.println("\n================================");
        System.out.println("⚔️  BATALHA INICIADA!");
        System.out.println(heroi.getNome() + " VS " + monstro.getNome());
        System.out.println("================================");
    }

    private void exibirStatusBatalha() {

        heroi.exibirStatus();
        System.out.println();
        monstro.exibirStatus();
    }

    private int lerEscolha() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }
}