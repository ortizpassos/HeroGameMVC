package controller;

import model.Heroi;
import model.herois.Hercules;
import model.herois.Perseu;
import model.herois.Aquiles;

import java.util.*;

public class TorreController {
    private Heroi jogador;
    private List<Heroi> inimigos;
    private Scanner scanner;

    private static final String RESET = "\u001B[0m";
    private static final String VERDE = "\u001B[32m";
    private static final String VERMELHO = "\u001B[31m";
    private static final String AMARELO = "\u001B[33m";
    private static final String AZUL = "\u001B[34m";

    public TorreController(Heroi jogador, Scanner scanner) {
        this.jogador = jogador;
        this.scanner = scanner;
        this.inimigos = new ArrayList<>();
        inimigos.add(new Hercules());
        inimigos.add(new Perseu());
        inimigos.add(new Aquiles());
        inimigos.removeIf(i -> i.getNome().equals(jogador.getNome()));
    }

    public void iniciarTorre() {
        System.out.println(AZUL + "\nDistribua seus pontos de atributos!" + RESET);
        distribuirPontosJogador(jogador);

        System.out.println(VERDE + "\nVocê escolheu: " + jogador.getNome() + RESET);
        System.out.println(AMARELO + "Iniciando a subida na torre...\n" + RESET);

        List<Heroi> inimigosRestantes = new ArrayList<>(inimigos);
        Random random = new Random();
        int andar = 1;

        while (!inimigosRestantes.isEmpty()) {
            Heroi inimigo = inimigosRestantes.remove(random.nextInt(inimigosRestantes.size()));
            System.out.println(AZUL + "Andar " + andar + ": Você encontrou " + inimigo.getNome() + "!" + RESET);

            boolean venceu = true; // Placeholder

            if (venceu) {
                System.out.println(VERDE + jogador.getNome() + " venceu e sobe!\n" + RESET);
                jogador.adicionarPontosAcao(3);
                jogador.curar(10);
                System.out.println(VERDE + "Vida atual: " + jogador.getAtributos().get("vidaAtual") + RESET);
            } else {
                System.out.println(VERMELHO + jogador.getNome() + " foi derrotado!" + RESET);
                return;
            }
            andar++;
        }
        System.out.println(AMARELO + "Parabéns! Torre concluída!" + RESET);
    }

    private void distribuirPontosJogador(Heroi jogador) {
        String[] nomes = {"forca", "agilidade", "inteligencia", "constituicao"};
        System.out.println("\nVocê tem " + jogador.getPontosDisponiveis() + " pontos.");
        while (jogador.getPontosDisponiveis() > 0) {
            System.out.println("Restantes: " + jogador.getPontosDisponiveis());
            System.out.println("1-Força  2-Agilidade  3-Inteligência  4-Constituição");
            int escolha;
            try {
                escolha = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(VERMELHO + "Entrada inválida." + RESET);
                continue;
            }
            if (escolha < 1 || escolha > 4) {
                System.out.println(VERMELHO + "Opção inválida." + RESET);
                continue;
            }
            System.out.print("Qtd para " + nomes[escolha - 1] + ": ");
            int qtd;
            try {
                qtd = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(VERMELHO + "Número inválido." + RESET);
                continue;
            }
            jogador.distribuirPontos(nomes[escolha - 1], qtd);
            System.out.println(VERDE + "Atributos: " + jogador.getAtributos() + RESET);
        }
        System.out.println(AMARELO + "Distribuição concluída." + RESET);
        System.out.println(jogador.getAtributos());
    }
}
