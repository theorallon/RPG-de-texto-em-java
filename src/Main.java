import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("----------------------------------");
        System.out.println("-      ⚔️ DUNGEON QUEST ⚔️      -");
        System.out.println("----------------------------------");

        System.out.print("Digite o nome do herói: ");
        String nomeHeroi = scanner.next();

        Heroi heroi = new Heroi(nomeHeroi, 100, 20, 5);

        // Itens iniciais
        heroi.adicionarItem(new Item("Poção Pequena", "cura", 20));
        heroi.adicionarItem(new Item("Poção Grande", "cura", 50));
        heroi.adicionarItem(new Item("Erva Medicinal", "cura", 15));

        Monstro[] monstros = {
                new Monstro("Goblin", "👺", 40, 12, 2, 20),
                new Monstro("Vampiro", "🧛", 80, 22, 7, 60), // novo monstro
                new Monstro("Esqueleto", "💀", 50, 15, 3, 30), // novo monstro
                new Monstro("Dragão Negro", "🐉", 120, 28, 10, 100)
        };

        for (Monstro monstro : monstros) {
            Batalha batalha = new Batalha(heroi, monstro, scanner);
            if (!batalha.iniciar()) {
                System.out.println("Game Over!");
                scanner.close();
                return;
            }
        }

        System.out.println("🏆 Dungeon Completa!");
        scanner.close();
    }
}