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

    public boolean iniciar() {

        while (heroi.estaVivo() && monstro.estaVivo()) {

            heroi.exibirStatus();
            monstro.exibirStatus();

            System.out.println("\nO que fazer?");
            System.out.println("[1] Atacar");
            System.out.println("[2] Usar Poção (" + heroi.getPocoes() + ")");
            System.out.println("[3] Usar Item do Inventário"); // novo

            int escolha = scanner.nextInt();

            switch (escolha) {
                case 1:
                    int dano = heroi.atacar();
                    monstro.receberDano(dano);
                    break;

                case 2:
                    heroi.usarPocao();
                    break;

                case 3: // novo
                    heroi.listarInventario();
                    System.out.println("Qual item?");
                    int idx = scanner.nextInt() - 1;
                    heroi.usarItem(idx);
                    break;

                default:
                    System.out.println("Turno perdido!");
            }

            if (monstro.estaVivo()) {
                int dano = monstro.atacar();
                heroi.receberDano(dano);
            }
        }

        if (heroi.estaVivo()) {
            System.out.println("🎉 Vitória!");
            heroi.ganharXp(monstro.getXpRecompensa());
            return true;
        } else {
            System.out.println("💀 Derrota!");
            return false;
        }
    }
}