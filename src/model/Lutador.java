package model;

import java.util.Map;

public interface Lutador {
    String getNome();
    boolean estaVivo();
    int getVidaAtual();
    int getVidaMaxima();
    int atacar();
    int calcularDefesa();
    void aplicarDano(int dano);
    int getAgilidade();
    int getPontosAcao();
    void gastarPontosAcao(int qtd);
    void adicionarPontosAcao(int qtd);
    int ataqueEspecialBase();
    Map<String, Integer> getAtributos();
}
