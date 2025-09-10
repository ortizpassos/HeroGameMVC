package model;

public abstract class Personagem {
    private String nome;
    private int vida;
    private int ataque;
    private int defesa;

    public Personagem(String nome, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getVida() { return vida; }
    public void setVida(int vida) { this.vida = Math.max(0, vida); }

    public int getAtaque() { return ataque; }
    public void setAtaque(int ataque) { this.ataque = ataque; }

    public int getDefesa() { return defesa; }
    public void setDefesa(int defesa) { this.defesa = defesa; }

    public boolean estaVivo() { return vida > 0; }

    public void receberDano(int dano) {
        int danoFinal = Math.max(0, dano - getDefesa());
        setVida(getVida() - danoFinal);
    }

    public void curar(int valor) {
        setVida(getVida() + valor);
    }

    public abstract int atacar();

    public int getPontosDisponiveis() {
        return 0;
    }
}
