package controller;

import model.Heroi;

import java.util.Random;
import java.util.Scanner;

public class BatalhaController {

    private final Heroi jogador;
    private final Heroi inimigo;
    private final Scanner scanner;
    private final Random random = new Random();

    private static final String RESET = "\u001B[0m";
    private static final String VERDE = "\u001B[32m";
    private static final String VERMELHO = "\u001B[31m";
    private static final String AMARELO = "\u001B[33m";
    private static final String AZUL = "\u001B[34m";
    private static final String ROXO = "\u001B[35m";

    private enum Acao { ATACAR, ESPECIAL, DEFENDER, FUGIR }

    public BatalhaController(Heroi jogador, Heroi inimigo, Scanner scanner) {
        this.jogador = jogador;
        this.inimigo = inimigo;
        this.scanner = scanner;
    }

    public boolean iniciar() {
        System.out.println(AZUL + "\n--- BATALHA: " + jogador.getNome() + " vs " + inimigo.getNome() + " ---" + RESET);

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            exibirStatus();

            Acao acaoJogador = escolherAcaoJogador();
            Acao acaoInimigo = escolherAcaoInimigo();

            boolean jogadorDefendendo = acaoJogador == Acao.DEFENDER;
            boolean inimigoDefendendo = acaoInimigo == Acao.DEFENDER;

            if (acaoJogador == Acao.FUGIR) {
                if (tentarFuga(jogador, inimigo)) {
                    System.out.println(VERMELHO + "Você fugiu da batalha! Isso conta como derrota." + RESET);
                    return false; // Fugir = derrota
                } else {
                    System.out.println(VERMELHO + "Fuga falhou!" + RESET);
                }
            }

            if (acaoInimigo == Acao.FUGIR) {
                if (tentarFuga(inimigo, jogador)) {
                    System.out.println(VERDE + inimigo.getNome() + " fugiu. Vitória técnica." + RESET);
                    return true;
                }
            }

            // Determinar ordem (agilidade)
            boolean jogadorPrimeiro = jogador.getAgilidade() >= inimigo.getAgilidade();

            resolverTurno(jogadorPrimeiro, acaoJogador, acaoInimigo, jogadorDefendendo, inimigoDefendendo);

        }

        if (jogador.estaVivo()) {
            System.out.println(VERDE + "\nVitória sobre " + inimigo.getNome() + "!" + RESET);
            recompensarJogador();
            return true;
        } else {
            System.out.println(VERMELHO + "\nVocê foi derrotado por " + inimigo.getNome() + "." + RESET);
            return false;
        }
    }

    private void resolverTurno(boolean jogadorPrimeiro,
                               Acao acaoJogador, Acao acaoInimigo,
                               boolean jogadorDefendendo, boolean inimigoDefendendo) {

        if (jogadorPrimeiro) {
            executarAcao(jogador, inimigo, acaoJogador, inimigoDefendendo);
            if (inimigo.estaVivo())
                executarAcao(inimigo, jogador, acaoInimigo, jogadorDefendendo);
        } else {
            executarAcao(inimigo, jogador, acaoInimigo, jogadorDefendendo);
            if (jogador.estaVivo())
                executarAcao(jogador, inimigo, acaoJogador, inimigoDefendendo);
        }
    }

    private void executarAcao(Heroi atacante, Heroi defensor, Acao acao, boolean defensorDefendendo) {
        if (!atacante.estaVivo() || !defensor.estaVivo()) return;

        switch (acao) {
            case ATACAR -> realizarAtaque(atacante, defensor, defensorDefendendo, false);
            case ESPECIAL -> {
                if (atacante.getPontosAcao() >= 2) {
                    atacante.gastarPontosAcao(2);
                    realizarAtaque(atacante, defensor, defensorDefendendo, true);
                } else {
                    System.out.println(AMARELO + atacante.getNome() + " tentou especial sem PA. Ataque normal." + RESET);
                    realizarAtaque(atacante, defensor, defensorDefendendo, false);
                }
            }
            case DEFENDER -> System.out.println(ROXO + atacante.getNome() + " se defende." + RESET);
            case FUGIR -> {
                // Tratado antes
            }
        }
    }

    private void realizarAtaque(Heroi atacante, Heroi defensor, boolean defensorDefendendo, boolean especial) {
        int ataqueBase = atacante.atacar();
        if (especial) {
            ataqueBase += (int)((atacante.getForca() + atacante.getInteligencia()) * 0.6);
            System.out.println(ROXO + atacante.getNome() + " usa ESPECIAL!" + RESET);
        }
        int defesa = defensor.calcularDefesa();
        if (defensorDefendendo) defesa *= 2;

        int danoLiquido = ataqueBase - defesa;
        if (danoLiquido < 0) danoLiquido = 0;
        if (danoLiquido == 0) {
            System.out.println(AMARELO + defensor.getNome() + " anulou o ataque de " + atacante.getNome() + "." + RESET);
        } else {
            defensor.aplicarDano(danoLiquido);
            System.out.println(VERDE + atacante.getNome() + " causa " + danoLiquido +
                    " de dano em " + defensor.getNome() + "." + RESET);
        }
    }

    private boolean tentarFuga(Heroi quemFoge, Heroi oponente) {
        int chance = 40 + (quemFoge.getAgilidade() - oponente.getAgilidade()) * 5;
        if (chance < 10) chance = 10;
        if (chance > 90) chance = 90;
        return random.nextInt(100) < chance;
    }

    private Acao escolherAcaoJogador() {
        while (true) {
            System.out.println("\nAção:");
            System.out.println("1-Atacar  2-Especial(PA>=2)  3-Defender  4-Fugir");
            System.out.print("Escolha: ");
            String in = scanner.nextLine().trim();
            switch (in) {
                case "1" -> { return Acao.ATACAR; }
                case "2" -> { return Acao.ESPECIAL; }
                case "3" -> { return Acao.DEFENDER; }
                case "4" -> { return Acao.FUGIR; }
                default -> System.out.println(VERMELHO + "Opção inválida." + RESET);
            }
        }
    }

    private Acao escolherAcaoInimigo() {
        int r = random.nextInt(100);
        if (r < 55) return Acao.ATACAR;
        if (r < 70) return Acao.DEFENDER;
        if (r < 85) return Acao.ESPECIAL;
        return Acao.FUGIR;
    }

    private void exibirStatus() {
        System.out.println(AZUL + "\nStatus:");
        System.out.printf("%s Vida: %d/%d PA:%d%n", jogador.getNome(), jogador.getVidaAtual(), jogador.getVidaMaxima(), jogador.getPontosAcao());
        System.out.printf("%s Vida: %d/%d PA:%d%n", inimigo.getNome(), inimigo.getVidaAtual(), inimigo.getVidaMaxima(), inimigo.getPontosAcao());
        System.out.print(RESET);
    }

    private void recompensarJogador() {
        int pontos = 3;
        jogador.adicionarPontosDisponiveis(pontos);
        System.out.println(VERDE + "Recompensa: +" + pontos + " pontos de atributo." + RESET);
        distribuirPontosPosVitoria(pontos);
    }

    private void distribuirPontosPosVitoria(int pontos) {
        while (pontos > 0) {
            System.out.println(AMARELO + "Pontos restantes: " + pontos + RESET);
            System.out.println("Atributos: forca, agilidade, inteligencia, constituicao");
            System.out.print("Aumentar: ");
            String atributo = scanner.nextLine().trim().toLowerCase();
            if (!atributo.matches("forca|agilidade|inteligencia|constituicao")) {
                System.out.println(VERMELHO + "Atributo inválido." + RESET);
                continue;
            }
            System.out.print("Qtd (<= " + pontos + "): ");
            String entrada = scanner.nextLine().trim();
            int qtd;
            try {
                qtd = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println(VERMELHO + "Número inválido." + RESET);
                continue;
            }
            if (qtd <= 0 || qtd > pontos) {
                System.out.println(VERMELHO + "Quantidade inválida." + RESET);
                continue;
            }
            jogador.distribuirPontos(atributo, qtd);
            pontos -= qtd;
            System.out.println(VERDE + "Atual: " + jogador.getAtributos() + RESET);
        }
    }
}
