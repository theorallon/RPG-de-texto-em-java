
public class Heroi {

    private String nome;
    private int vidaMaxima;
    private int vidaAtual;
    private int ataque;
    private int defesa;
    private int pocoes;
    private int venenos;
    private int xpMax;
    private int xp;
    private int nivel;

    public Heroi(String nome, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.vidaMaxima = vida;
        this.vidaAtual = vida;
        this.ataque = ataque;
        this.defesa = defesa;
        this.pocoes = 3;
        this.venenos = 2;
        this.xpMax = 40;
        this.xp = 0;
        this.nivel = 1;
    }

    public String getNome() {return nome;}
    public int getVida()    { return  vidaAtual; }
    public int getAtaque()  { return ataque; }
    public int getDefesa()  { return defesa; }
    public int getPocoes()  { return pocoes; }
    public int getVeneno()  { return venenos; }
    public int getXp()      { return xp; }


    public int atacar() {
        int variacao = (int)(Math.random() * 10) - 5;
        return ataque + variacao;
    }

    public void receberDano(int dano) {
        int danoReal = dano - defesa;
        if(danoReal < 1) danoReal = 1;

        vidaAtual -= danoReal;
        if(vidaAtual < 0) vidaAtual = 0;

        System.out.println(" 💔" + nome + " recebeu " + danoReal + " de dano! "
                + "[❤️ " + vidaAtual + "/" + vidaMaxima + "]");

    }

    //para o heroi usar o veneno
    public void usarVeneno() {
        venenos--;
        System.out.println("Você envenenou seu inimigo!");
    }

    public boolean usarPocao() {
        if (pocoes <= 0) {
            System.out.println(" ❌ Sem poções!");
            return false;
        }
        if (vidaAtual == vidaMaxima){
            System.out.println(" ⚠️ Vida já está cheia! Poção não foi usada.");
            return false;
        }

        int cura = 30;
        vidaAtual += cura;
        if ( vidaAtual > vidaMaxima) vidaAtual = vidaMaxima;

        pocoes--;
        System.out.println(" 🧪 " + nome + " usou poção! +30 💚 "
                + "[💚 " + vidaAtual + "/" + vidaMaxima + "] [Poções: " + pocoes + "]");
        return true;
    }

    //repensar o metodo de nivel
    public void ganharXp(int quantidade) {
        xp += quantidade;
        System.out.println(" ⭐⬆" + quantidade + " XP! [Total: " + xp + "]");
        if(nivel <= 2) {
            xpMax = 40;
            vidaMaxima = 120
            vidaAtual += 10;
            if (vidaAtual <= 60) {
                pocoes ++;
            } else {
                veneno ++;
            }
        } else if (nivel <= 5) {
            xpMax = 60
            vidaMaxima = 150;
            vidaAtual += 20
            if (vidaAtual <= 75) {
                pocoes ++;
            } else {
                veneno ++;
            }
        } else {
            xpmax = 100
            vidaMaxima = 200
            vidaAtual += 30
            if (vidaAtual <= 90) {
                pocoes ++;
            } else {
                veneno ++;
            }
        }


        if (xp >= xpMax) {
            xp = 0;
            nivel++;
        }

    }

    public boolean estaVivo() {
        return vidaAtual > 0;
    }

    public void exibirStatus() {
        System.out.println("\n🦸‍♂️ " + nome);
        System.out.println(" ❤️ Vida: " + vidaAtual + "/" + vidaMaxima);
        System.out.println(" ⚔️ Ataque: " + ataque);
        System.out.println(" 🛡️ Defesa: " + defesa);
        System.out.println(" 🧪 Poções: " + pocoes);
        System.out.println(" ⭐ XP: " + xp);

    }

}
