public class Item {

    private String nome;
    private String tipo;   // "cura"
    private int valor;

    public Item(String nome, String tipo, int valor) {
        this.nome = nome;
        this.tipo = tipo;
        this.valor = valor;
    }

    public void usar(Heroi heroi) {
        if (tipo.equals("cura")) {
            heroi.curar(valor); // novo
            System.out.println("🧪 " + nome + " foi usado!");
        }
    }

    public String getDescricao() {
        return nome + " [" + tipo + " +" + valor + "]";
    }

    public String getNome() { return nome; }
    public String getTipo() { return tipo; }
    public int getValor() { return valor; }
}