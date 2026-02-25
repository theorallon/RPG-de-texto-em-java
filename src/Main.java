import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        exibirTitulo(); // título aparece antes de pedir o nome

        System.out.print("\n🦸 Digite o nome do seu herói: ");
        String nomeHeroi = scanner.next();

        Heroi heroi = new Heroi(nomeHeroi, 100, 20, 5);

        System.out.println("\n✅ Herói criado com sucesso!");
        heroi.exibirStatus();

        // Itens iniciais — Atividade 02 // novo
        heroi.adicionarItem(new Item("Poção Pequena", "cura", 20));
        heroi.adicionarItem(new Item("Poção Grande", "cura", 50));
        heroi.adicionarItem(new Item("Erva Medicinal", "cura", 15));

        Monstro[] monstros = {
                new Monstro("Goblin", "👺", 40, 12, 2, 20),
                new Monstro("Vampiro", "🧛", 80, 22, 7, 60), // novo monstro
                new Monstro("Esqueleto", "💀", 50, 15, 3, 30), // novo monstro
                new Monstro("Troll", "👾", 110, 20, 12, 75),
                new Monstro("Dragão Negro", "🐉", 120, 28, 10, 100)
        };

        int vitorias = 0;

        for (Monstro monstro : monstros) {

            System.out.println("\n🗺️ Você avança pela dungeon...");
            System.out.println("🚪 Um " + monstro.getNome() + " bloqueia o caminho!");

            System.out.println("\n[1] Lutar");
            System.out.println("[2] Fugir (pula essa batalha)");
            System.out.print("Escolha: ");

            int opcao;
            try {
                opcao = scanner.nextInt();
            } catch (Exception e) {
                opcao = 1;
                scanner.nextLine();
            }

            if (opcao == 2) {
                System.out.println("🏃 Você fugiu para o próximo corredor...");
                continue;
            }

            Batalha batalha = new Batalha(heroi, monstro, scanner);
            boolean venceu = batalha.iniciar();

            if (venceu) {
                vitorias++;
                System.out.println("\n[Pressione ENTER para continuar]");
                scanner.nextLine();
                scanner.nextLine();
            } else {
                exibirGameOver(nomeHeroi, vitorias, heroi.getXp());
                scanner.close();
                return;
            }
        }

        exibirVitoria(heroi, vitorias);

        scanner.close();
    }

    // =========================
    // MÉTODOS AUXILIARES
    // =========================

    private static void exibirTitulo() {
        System.out.println("----------------------------------");
        System.out.println("-      ⚔️ DUNGEON QUEST ⚔️      -");
        System.out.println("----------------------------------");
    }

    private static void exibirGameOver(String nome, int vitorias, int xp) {
        System.out.println("----------------------------------");
        System.out.println("-          ☠️ GAME OVER          -");
        System.out.println("----------------------------------");
        System.out.println("Fim da jornada de " + nome);
        System.out.println("Vitórias: " + vitorias);
        System.out.println("XP Total: " + xp);
    }

    private static void exibirVitoria(Heroi heroi, int vitorias) {
        System.out.println("----------------------------------");
        System.out.println("-       👑 DUNGEON COMPLETA!      -");
        System.out.println("----------------------------------");
        System.out.println("Parabéns, " + heroi.getNome() + "!");
        System.out.println("Vitórias: " + vitorias);
        System.out.println("XP Total: " + heroi.getXp());
        heroi.exibirStatus();
    }
}