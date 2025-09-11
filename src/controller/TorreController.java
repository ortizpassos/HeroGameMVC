package controller;

import model.Heroi;
import model.Lutador;
import model.deuses.Ares;
import model.deuses.Atena;
import model.deuses.Poseidon;
import model.deuses.Hades;
import model.deuses.Zeus;

import java.util.*;

public class TorreController {
    private Heroi jogador;
    private Scanner scanner;

    private static final String RESET = "\u001B[0m";
    private static final String VERDE = "\u001B[32m";
    private static final String VERMELHO = "\u001B[31m";
    private static final String AMARELO = "\u001B[33m";
    private static final String AZUL = "\u001B[34m";
    private static final String ROXO = "\u001B[35m";

    public TorreController(Heroi jogador, Scanner scanner) {
        this.jogador = jogador;
        this.scanner = scanner;
    }

    public void iniciarTorre() {
        System.out.println(AZUL + "\nDistribua seus pontos de atributos!" + RESET);
        distribuirPontosJogador(jogador);

        System.out.println(VERDE + "\nVocê inicia a ascensão enfrentando os deuses!" + RESET);

        List<Lutador> deuses = Arrays.asList(
            new Ares(),
            new Atena(),
            new Poseidon(),
            new Hades(),
            new Zeus()
        );

        int andar = 1;
        for (Lutador deus : deuses) {
            System.out.println(ROXO + "\n===== ANDAR " + andar + " =====" + RESET);
            System.out.println(AZUL + "Você enfrenta: " + deus.getNome() + RESET);

            BatalhaController batalha = new BatalhaController(jogador, deus, scanner);
            boolean venceu = batalha.iniciar();

            if (!venceu || !jogador.estaVivo()) {
                System.out.println(VERMELHO + "Você tombou na torre." + RESET);
                return;
            }

            if (deus instanceof Zeus) {
                System.out.println(VERDE + "\nVocê derrotou ZEUS! Tornou-se o novo soberano do Olimpo!" + RESET);
            } else {
                System.out.println(AMARELO + "Você avança para o próximo patamar..." + RESET);
            }
            andar++;
        }

        System.out.println(VERDE + "\nTorre concluída. Glória eterna!" + RESET);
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
