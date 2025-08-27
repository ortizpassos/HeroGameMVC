import controller.TorreController;
import model.herois.Hercules;
import model.herois.Perseu;
import model.herois.Aquiles;
import model.Heroi;

import java.util.Scanner;

public class Main {

    // Cores
    private static final String RESET = "\u001B[0m";
    private static final String VERDE = "\u001B[32m";
    private static final String VERMELHO = "\u001B[31m";
    private static final String AMARELO = "\u001B[33m";
    private static final String AZUL = "\u001B[34m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Heroi heroiEscolhido = null;

        System.out.println(AMARELO + "🏛️  Bem-vindo à Torre dos Deuses!" + RESET);
        System.out.println("Escolha seu herói:");

        System.out.println("1 - Hércules (Força bruta, Vida alta)");
        System.out.println("2 - Perseu (Ataque equilibrado, Defesa média)");
        System.out.println("3 - Aquiles (Ataque rápido, Vida média)");

        int opcao = scanner.nextInt();
        scanner.nextLine(); // consumir enter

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
                System.out.println(VERMELHO + "Opção inválida! Hércules será escolhido por padrão." + RESET);
                heroiEscolhido = new Hercules();
        }

        // Iniciar a torre
        TorreController torre = new TorreController(heroiEscolhido);
        torre.iniciarTorre();

        System.out.println(AMARELO + "\nObrigado por jogar!" + RESET);
        scanner.close();
    }
}
