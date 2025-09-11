package model;

import java.util.HashMap;
import java.util.Map;

public abstract class Heroi implements Lutador {
    private final String nome;
    private int pontosDisponiveis = 10;

    private int forca;
    private int agilidade;
    private int inteligencia;
    private int constituicao;

    private int vidaMaxima;
    private int vidaAtual;
    private int pontosAcao;

    public Heroi(String nome, int forcaBase, int agilidadeBase, int inteligenciaBase,
                 int constituicaoBase, int vidaBase, int paBase) {
        this.nome = nome;
        this.forca = forcaBase;
        this.agilidade = agilidadeBase;
        this.inteligencia = inteligenciaBase;
        this.constituicao = constituicaoBase;
        this.vidaMaxima = vidaBase;
        this.vidaAtual = vidaBase;
        this.pontosAcao = paBase;
    }

    public String getNome() { return nome; }
    public int getPontosDisponiveis() { return pontosDisponiveis; }

    public int getForca() { return forca; }
    public int getAgilidade() { return agilidade; }
    public int getInteligencia() { return inteligencia; }
    public int getConstituicao() { return constituicao; }

    public int getVidaMaxima() { return vidaMaxima; }
    public int getVidaAtual() { return vidaAtual; }
    public int getPontosAcao() { return pontosAcao; }

    public int getVida() { return vidaAtual; }
    public void setVida(int vida) {
        if (vida < 0) vida = 0;
        if (vida > vidaMaxima) vida = vidaMaxima;
        this.vidaAtual = vida;
    }
    public boolean estaVivo() { return vidaAtual > 0; }

    // Cálculos básicos
    public int calcularAtaqueBase() {
        return forca + (agilidade / 2);
    }

    public int calcularDefesa() {
        return constituicao + (agilidade / 3);
    }

    public int atacar() {
        return calcularAtaqueBase() + (int)(Math.random() * 4); // variação 0..3
    }

    public void aplicarDano(int dano) {
        if (dano < 0) dano = 0;
        setVida(vidaAtual - dano);
    }

    public void adicionarPontosAcao(int qtd) {
        if (qtd > 0) this.pontosAcao += qtd;
    }

    public void gastarPontosAcao(int qtd) {
        if (qtd <= 0) return;
        if (pontosAcao >= qtd) pontosAcao -= qtd;
    }

    public void curar(int qtd) {
        if (qtd <= 0) return;
        setVida(vidaAtual + qtd);
    }

    public void adicionarPontosDisponiveis(int qtd) {
        if (qtd > 0) this.pontosDisponiveis += qtd;
    }

    public void distribuirPontos(String atributo, int quantidade) {
        if (quantidade <= 0 || pontosDisponiveis <= 0) return;
        if (quantidade > pontosDisponiveis) quantidade = pontosDisponiveis;

        switch (atributo.toLowerCase()) {
            case "forca" -> forca += quantidade;
            case "agilidade" -> agilidade += quantidade;
            case "inteligencia" -> inteligencia += quantidade;
            case "constituicao" -> {
                constituicao += quantidade;
                vidaMaxima += quantidade * 2;
                vidaAtual += quantidade * 2;
                if (vidaAtual > vidaMaxima) vidaAtual = vidaMaxima;
            }
            default -> { return; }
        }
        pontosDisponiveis -= quantidade;
    }

    public Map<String, Integer> getAtributos() {
        Map<String, Integer> mapa = new HashMap<>();
        mapa.put("forca", forca);
        mapa.put("agilidade", agilidade);
        mapa.put("inteligencia", inteligencia);
        mapa.put("constituicao", constituicao);
        mapa.put("vidaAtual", vidaAtual);
        mapa.put("vidaMaxima", vidaMaxima);
        mapa.put("pontosAcao", pontosAcao);
        mapa.put("pontosDisponiveis", pontosDisponiveis);
        return mapa;
    }

    public int ataqueEspecialBase() {
        // Especial do herói enfatiza força e inteligência, com suporte da agilidade
        double valor = (getForca() * 1.2) + (getInteligencia() * 0.8) + (getAgilidade() * 0.5);
        return (int)Math.round(valor);
    }
}
