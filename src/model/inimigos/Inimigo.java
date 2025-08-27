package model.inimigos;

import model.personagem.Personagem;
import model.habilidades.Habilidade;

public class Inimigo extends Personagem {
    private Habilidade habilidade;

    public Inimigo(String nome, int vida, Habilidade habilidade) {
        super(nome, vida);
        this.habilidade = habilidade;
    }

    @Override
    public void atacar(Personagem alvo) {
        int dano = habilidade.usar();
        alvo.receberDano(dano);
        System.out.println(nome + " usou " + habilidade.getNome() + " causando " + dano + " de dano em " + alvo.getNome());
    }
}
