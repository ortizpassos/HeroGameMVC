package model.personagem;

import model.habilidades.Habilidade;
import model.habilidades.RaioDivino;

abstract class Personagem {
    private String nome;
    private int vida;
    private int ataque;
    private Habilidade arma;
    private RaioDivino poder;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public Habilidade getArma() {
        return arma;
    }

    public void setArma(Habilidade arma) {
        this.arma = arma;
    }

    public RaioDivino getPoder() {
        return poder;
    }

    public void setPoder(RaioDivino poder) {
        this.poder = poder;
    }

    public Personagem(String nome, int vida, int ataque, Habilidade arma, RaioDivino poder) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.arma = arma;
        this.poder = poder;
    }

    public void receberDano(int dano) {
        this.vida -= dano;
        if (this.vida < 0) {
            this.vida = 0;
        }

    }

    public boolean estaVivo() {
        return this.vida > 0;
    }
}
