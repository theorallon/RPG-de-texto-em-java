import java.util.ArrayList;

public class Heroi {

    private String nome;
    private int vidaMaxima;
    private int vidaAtual;
    private int ataque;
    private int defesa;
    private int pocoes = 3;
    private int xp = 0;
    private int nivel = 1; // novo

    // novo
    private ArrayList<Item> inventario = new ArrayList<>();

    public Heroi(String nome, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.vidaMaxima = vida;
        this.vidaAtual = vida;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    public String getNome() { return nome; }
    public int getPocoes() { return pocoes; }
    public int getXp() { return xp; }
    public int getNivel() { return nivel; } // novo

    public int atacar() {
        int variacao = (int)(Math.random() * 10) - 5;
        return ataque + variacao;
    }

    public void receberDano(int dano) {
        int danoReal = dano - defesa;
        if (danoReal < 1) danoReal = 1;
        vidaAtual -= danoReal;
        if (vidaAtual < 0) vidaAtual = 0;

        System.out.println("💔 " + nome + " recebeu " + danoReal +
                " de dano! [❤️ " + vidaAtual + "/" + vidaMaxima + "]");
    }

    public void curar(int valor) { // novo
        vidaAtual += valor;
        if (vidaAtual > vidaMaxima) vidaAtual = vidaMaxima;
        System.out.println("❤️ +" + valor + " Vida!");
    }

    public boolean usarPocao() {
        if (pocoes <= 0) {
            System.out.println("❌ Sem poções!");
            return false;
        }

        curar(30);
        pocoes--;
        return true;
    }

    // ---------- INVENTÁRIO ----------

    public void adicionarItem(Item item) { // novo
        inventario.add(item);
        System.out.println("🎒 " + item.getNome() + " adicionado!");
    }

    public void listarInventario() { // novo
        if (inventario.isEmpty()) {
            System.out.println("🎒 Inventário vazio.");
            return;
        }

        System.out.println("🎒 Inventário:");
        for (int i = 0; i < inventario.size(); i++) {
            System.out.println("[" + (i+1) + "] " +
                    inventario.get(i).getDescricao());
        }
    }

    public boolean usarItem(int indice) { // novo
        if (indice < 0 || indice >= inventario.size()) {
            System.out.println("❌ Item inválido!");
            return false;
        }

        Item item = inventario.get(indice);
        item.usar(this);
        inventario.remove(indice);
        return true;
    }

    // ---------- XP E NÍVEL ----------

    public void ganharXp(int quantidade) {
        xp += quantidade;
        System.out.println("⭐ +" + quantidade + " XP! (Total: " + xp + ")");
        verificarNivel(); // novo
    }

    // novo
    private void verificarNivel() {
        int xpNecessario = nivel * 100; // fórmula nível × 100

        if (xp >= xpNecessario) {
            nivel++;
            ataque += 5;
            defesa += 2;
            vidaMaxima += 20;
            vidaAtual += 20;
            pocoes += 1;

            if (vidaAtual > vidaMaxima) vidaAtual = vidaMaxima;

            System.out.println("\n✨✨✨ LEVEL UP! ✨✨✨");
            System.out.println(nome + " chegou ao Nível " + nivel + "!");
            System.out.println("⚔️ +5 Ataque | 🛡️ +2 Defesa | ❤️ +20 Vida | 🧪 +1 Poção");
        }
    }

    public boolean estaVivo() {
        return vidaAtual > 0;
    }

    public void exibirStatus() {
        System.out.println("\n🦸 " + nome);
        System.out.println("🏅 Nível: " + nivel);
        System.out.println("❤️ Vida: " + vidaAtual + "/" + vidaMaxima);
        System.out.println("⚔️ Ataque: " + ataque);
        System.out.println("🛡️ Defesa: " + defesa);
        System.out.println("🧪 Poções: " + pocoes);
        System.out.println("⭐ XP: " + xp);
    }
}