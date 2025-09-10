import controller.TorreController;
import model.herois.Hercules;
import model.herois.Perseu;
import model.herois.Aquiles;
import model.Heroi;

import java.util.Scanner;

public class Main {

    private static final String RESET = "\u001B[0m";
    private static final String VERDE = "\u001B[32m";
    private static final String VERMELHO = "\u001B[31m";
    private static final String AMARELO = "\u001B[33m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Heroi heroiEscolhido;

        System.out.println(AMARELO + "🏛️  Bem-vindo à Torre dos Deuses!" + RESET);
        System.out.println("Escolha seu herói:");
        System.out.println("1 - Hércules (Força bruta, Vida alta)");
        System.out.println("2 - Perseu (Ataque equilibrado, Defesa média)");
        System.out.println("3 - Aquiles (Ataque rápido, Vida média)");
        System.out.print("Opção: ");

        int opcao = lerInteiro(scanner);
        switch (opcao) {
            case 1 -> {
                heroiEscolhido = new Hercules();
                System.out.println(VERDE + "Você escolheu Hércules!" + RESET);
            }
            case 2 -> {
                heroiEscolhido = new Perseu();
                System.out.println(VERDE + "Você escolheu Perseu!" + RESET);
            }
            case 3 -> {
                heroiEscolhido = new Aquiles();
                System.out.println(VERDE + "Você escolheu Aquiles!" + RESET);
            }
            default -> {
                System.out.println(VERMELHO + "Opção inválida! Hércules escolhido por padrão." + RESET);
                heroiEscolhido = new Hercules();
            }
        }

        TorreController torre = new TorreController(heroiEscolhido, scanner);
        torre.iniciarTorre();

        System.out.println(AMARELO + "\nObrigado por jogar!" + RESET);
        scanner.close();
    }

    private static int lerInteiro(Scanner scanner) {
        while (true) {
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.print("Digite um número válido: ");
            }
        }
    }
}