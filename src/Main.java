//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Personagem heroi = new Personagem("Uketsu", 100, 20, 5);
        Personagem monstro = new Personagem("Goblin", 50, 10, 3);
        Personagem dragao = new Personagem("Dragão", 300, 50, 10);

        heroi.exibirStatus();
        System.out.println();
        monstro.exibirStatus();
        System.out.println();
        dragao.exibirStatus();

    }
}