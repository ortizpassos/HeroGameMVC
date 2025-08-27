package controller;

import model.Personagem;
import model.Heroi;
import model.deuses.Zeus;
import java.util.Scanner;
import java.util.Random;

public class BatalhaController {
    private Heroi heroi;
    private Personagem inimigo;
    private Scanner scanner;
    private Random rng;
    private boolean heroiDefendendo;
    private boolean inimigoDefendendo;

    // Cores ANSI
    private final String RESET = "\u001B[0m";
    private final String VERDE = "\u001B[32m";
    private final String VERMELHO = "\u001B[31m";
    private final String AMARELO = "\u001B[33m";
    private final String AZUL = "\u001B[34m";
    private final String ROXO = "\u001B[35m";

    public BatalhaController(Heroi heroi, Personagem inimigo) {
        this.heroi = heroi;
        this.inimigo = inimigo;
        this.scanner = new Scanner(System.in);
        this.rng = new Random();
        this.heroiDefendendo = false;
        this.inimigoDefendendo = false;
    }

    public boolean iniciarBatalha() {
        System.out.println("\n--- BATALHA ---");
        System.out.println(VERDE + heroi.getNome() + RESET + " VS " + VERMELHO + inimigo.getNome() + RESET);

        while (heroi.estaVivo() && inimigo.estaVivo()) {
            // ================= TURNO DO HEROI =================
            System.out.println("\n" + VERDE + "Vida do Herói: " + heroi.getVida() + RESET +
                    " | " + VERMELHO + "Vida do Inimigo: " + inimigo.getVida() + RESET);
            System.out.println("Escolha sua ação:");
            System.out.println("1 - Ataque básico");
            System.out.println("2 - Ataque especial");
            System.out.println("3 - Defender");
            System.out.println("4 - Fugir");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // consumir enter

            switch(opcao) {
                case 1:
                    System.out.println(VERDE + "Você usa ataque básico!" + RESET);
                    int danoBasico = heroi.atacar();
                    if (inimigoDefendendo) {
                        danoBasico /= 2;
                        System.out.println(AZUL + "Inimigo se defendeu! Dano reduzido para " + danoBasico + RESET);
                        inimigoDefendendo = false;
                    }
                    inimigo.setVida(inimigo.getVida() - danoBasico);
                    break;

                case 2:
                    System.out.println(AMARELO + "Você usa ataque especial!" + RESET);
                    if (rng.nextBoolean()) {
                        int danoEspecial = heroi.atacar() + 10;
                        if (inimigoDefendendo) {
                            danoEspecial /= 2;
                            System.out.println(AZUL + "Inimigo se defendeu! Dano reduzido para " + danoEspecial + RESET);
                            inimigoDefendendo = false;
                        }
                        System.out.println(AMARELO + "Ataque especial acertou! Dano: " + danoEspecial + RESET);
                        inimigo.setVida(inimigo.getVida() - danoEspecial);
                    } else {
                        System.out.println(ROXO + "Ataque especial falhou!" + RESET);
                    }
                    break;

                case 3:
                    System.out.println(AZUL + "Você se defende!" + RESET);
                    heroiDefendendo = true;
                    break;

                case 4:
                    System.out.println(ROXO + "Você fugiu da batalha!" + RESET);
                    return false;

                default:
                    System.out.println(VERDE + "Opção inválida! Ataque básico será usado." + RESET);
                    int danoDefault = heroi.atacar();
                    if (inimigoDefendendo) {
                        danoDefault /= 2;
                        System.out.println(AZUL + "Inimigo se defendeu! Dano reduzido para " + danoDefault + RESET);
                        inimigoDefendendo = false;
                    }
                    inimigo.setVida(inimigo.getVida() - danoDefault);
            }

            if (!inimigo.estaVivo()) {
                System.out.println(VERDE + inimigo.getNome() + " foi derrotado!" + RESET);
                return true;
            }

            // ================= TURNO DO INIMIGO =================
            System.out.println("\nTurno do inimigo...");
            int acaoInimigo = rng.nextInt(4) + 1;

            switch(acaoInimigo) {
                case 1:
                    System.out.println(VERMELHO + inimigo.getNome() + " usa ataque básico!" + RESET);
                    int dano = (inimigo instanceof Zeus && rng.nextBoolean())
                            ? ((Zeus) inimigo).atacarDuplo()
                            : inimigo.atacar();
                    if (heroiDefendendo) {
                        dano /= 2;
                        System.out.println(AZUL + "Você se defendeu! Dano reduzido para " + dano + RESET);
                        heroiDefendendo = false;
                    }
                    heroi.setVida(heroi.getVida() - dano);
                    break;

                case 2:
                    System.out.println(AMARELO + inimigo.getNome() + " tenta ataque especial!" + RESET);
                    if (rng.nextBoolean()) {
                        int danoEspecial = inimigo.atacar() + 10;
                        if (heroiDefendendo) {
                            danoEspecial /= 2;
                            System.out.println(AZUL + "Você se defendeu! Dano reduzido para " + danoEspecial + RESET);
                            heroiDefendendo = false;
                        }
                        System.out.println(AMARELO + "Ataque especial do inimigo acertou! Dano: " + danoEspecial + RESET);
                        heroi.setVida(heroi.getVida() - danoEspecial);
                    } else {
                        System.out.println(ROXO + "Ataque especial do inimigo falhou!" + RESET);
                    }
                    break;

                case 3:
                    System.out.println(AZUL + inimigo.getNome() + " se defende!" + RESET);
                    inimigoDefendendo = true;
                    break;

                case 4:
                    System.out.println(ROXO + inimigo.getNome() + " tentou fugir! Você vence a batalha." + RESET);
                    return true;
            }

            if (!heroi.estaVivo()) {
                System.out.println(VERMELHO + "❌ " + heroi.getNome() + " foi derrotado!" + RESET);
                return false;
            }
        }

        return false;
    }
}
