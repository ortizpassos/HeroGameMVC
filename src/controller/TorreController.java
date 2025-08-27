package controller;

import model.Heroi;
import model.deuses.*;
import model.Personagem;

import java.util.ArrayList;
import java.util.List;

public class TorreController {

    private Heroi heroi;
    private List<Personagem> deuses;
    private int pontos;

    // Cores ANSI
    private final String RESET = "\u001B[0m";
    private final String VERDE = "\u001B[32m";
    private final String VERMELHO = "\u001B[31m";
    private final String AMARELO = "\u001B[33m";
    private final String AZUL = "\u001B[34m";

    public TorreController(Heroi heroi) {
        this.heroi = heroi;
        this.pontos = 0;
        this.deuses = new ArrayList<>();
        carregarDeuses();
    }

    private void carregarDeuses() {
        // Ordem crescente de dificuldade
        deuses.add(new Ares());
        deuses.add(new Hades());
        deuses.add(new Poseidon());
        deuses.add(new Atena());
        deuses.add(new Zeus()); // Último deus
    }

    public void iniciarTorre() {
        System.out.println(VERDE + "🏛️  Iniciando a Torre dos Deuses..." + RESET);
        for (Personagem deus : deuses) {
            System.out.println("\n" + AMARELO + "Próximo desafio: " + deus.getNome() + RESET);

            BatalhaController batalha = new BatalhaController(heroi, deus);
            boolean vitoria = batalha.iniciarBatalha();

            if (vitoria) {
                pontos += 10; // pontos por vitória
                System.out.println(VERDE + "🎉 Você venceu " + deus.getNome() + "! Pontos: " + pontos + RESET);
                // Buff no herói a cada vitória
                heroi.setAtaque(heroi.getAtaque() + 2);
                heroi.setVida(heroi.getVida() + 10);
                System.out.println(AZUL + "Seu herói ficou mais forte! Vida: " + heroi.getVida() + ", Ataque: " + heroi.getAtaque() + RESET);
            } else {
                System.out.println(VERMELHO + "💀 Você foi derrotado por " + deus.getNome() + "! Pontos finais: " + pontos + RESET);
                return;
            }
        }
        System.out.println(VERDE + "\n🏆 Parabéns! Você conquistou todos os deuses e completou a torre!" + RESET);
        System.out.println(AMARELO + "Pontos finais: " + pontos + RESET);
    }
}
