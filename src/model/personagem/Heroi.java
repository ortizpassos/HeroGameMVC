package model.personagem;

import model.habilidades.Habilidade;

public class Heroi extends Personagem {
    private Habilidade habilidade;

    public Heroi(String nome, int vida, Habilidade habilidade) {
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
