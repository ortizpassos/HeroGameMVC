package model;

import java.util.HashMap;
import java.util.Map;

public abstract class Deus implements Lutador {
    private final String nome;
    private int poder;        // similar à força
    private int celeridade;   // similar à agilidade
    private int sabedoria;    // similar à inteligência
    private int resistencia;  // similar à constituição

    private int essenciaMaxima;
    private int essenciaAtual;
    private int pontosAcao;

    public Deus(String nome, int poder, int celeridade, int sabedoria, int resistencia,
                int essencia, int paBase) {
        this.nome = nome;
        this.poder = poder;
        this.celeridade = celeridade;
        this.sabedoria = sabedoria;
        this.resistencia = resistencia;
        this.essenciaMaxima = essencia;
        this.essenciaAtual = essencia;
        this.pontosAcao = paBase;
    }

    public String getNome() { return nome; }

    public int getPoder() { return poder; }
    public int getCeleridade() { return celeridade; }
    public int getSabedoria() { return sabedoria; }
    public int getResistencia() { return resistencia; }

    public int getVidaAtual() { return essenciaAtual; }
    public int getVidaMaxima() { return essenciaMaxima; }
    public int getPontosAcao() { return pontosAcao; }

    public boolean estaVivo() { return essenciaAtual > 0; }

    protected void setEssencia(int valor) {
        if (valor < 0) valor = 0;
        if (valor > essenciaMaxima) valor = essenciaMaxima;
        this.essenciaAtual = valor;
    }

    public int atacar() {
        // Ataque base dos deuses enfatiza poder e um pouco de celeridade
        return (int)Math.round(poder * 1.1 + celeridade * 0.4 + Math.random() * (poder / 2.0 + 3));
    }

    public int calcularDefesa() {
        return (int)Math.round(resistencia * 1.1 + sabedoria * 0.5 + celeridade * 0.3);
    }

    public void aplicarDano(int dano) {
        if (dano < 0) dano = 0;
        setEssencia(essenciaAtual - dano);
    }

    public void adicionarPontosAcao(int qtd) { if (qtd > 0) pontosAcao += qtd; }
    public void gastarPontosAcao(int qtd) { if (qtd > 0 && pontosAcao >= qtd) pontosAcao -= qtd; }

    public int getAgilidade() { return celeridade; }

    public int ataqueEspecialBase() {
        // Especial dos deuses enfatiza poder + sabedoria (divindade) e parte da celeridade
        double valor = poder * 1.5 + sabedoria * 1.0 + celeridade * 0.7;
        return (int)Math.round(valor);
    }

    public Map<String, Integer> getAtributos() {
        Map<String, Integer> map = new HashMap<>();
        map.put("poder", poder);
        map.put("celeridade", celeridade);
        map.put("sabedoria", sabedoria);
        map.put("resistencia", resistencia);
        map.put("essenciaAtual", essenciaAtual);
        map.put("essenciaMaxima", essenciaMaxima);
        map.put("pontosAcao", pontosAcao);
        return map;
    }
}
