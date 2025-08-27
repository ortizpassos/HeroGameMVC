package view;

import java.util.Scanner;
import model.herois.*;
import model.Heroi;

public class JogoView {
    private Scanner scanner = new Scanner(System.in);

    // Cores ANSI
    private final String RESET = "\u001B[0m";
    private final String VERDE = "\u001B[32m";
    private final String VERMELHO = "\u001B[31m";
    private final String AMARELO = "\u001B[33m";
    private final String AZUL = "\u001B[34m";

    public Heroi escolherHeroi() {
        System.out.println(AMARELO + "🏛️  Bem-vindo à Torre dos Deuses!" + RESET);
        System.out.println(AMARELO + "Escolha seu herói:" + RESET);
        System.out.println("1 - Hércules (Força bruta, Vida alta)");
        System.out.println("2 - Perseu (Ataque equilibrado, Defesa média)");
        System.out.println("3 - Aquiles (Ataque rápido, Vida média)");

        int opcao = scanner.nextInt();
        scanner.nextLine(); // consumir enter

        Heroi heroiEscolhido;
        switch(opcao) {
            case 1:
                heroiEscolhido = new Hercules();
                System.out.println(VERDE + "Você escolheu Hércules!" + RESET);
                break;
            case 2:
                heroiEscolhido = new Perseu();
                System.out.println(VERDE + "Você escolheu Perseu!" + RESET);
                break;
            case 3:
                heroiEscolhido = new Aquiles();
                System.out.println(VERDE + "Você escolheu Aquiles!" + RESET);
                break;
            default:
                heroiEscolhido = new Hercules();
                System.out.println(VERMELHO + "Opção inválida! Hércules será escolhido por padrão." + RESET);
        }

        return heroiEscolhido;
    }
}
