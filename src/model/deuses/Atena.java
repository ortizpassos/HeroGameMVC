package model.deuses;

import model.Deus;
import java.util.Random;

public class Atena extends Deus {
    private final Random rng = new Random();

    public Atena() { super("Atena", 9, 8, 12, 7, 120, 7); }

    @Override
    public int atacar() {
        System.out.println("\uD83D\uDEE1️ Atena usa sua lança sagrada!");
        // Leve variação adicional estratégica
        return super.atacar() + rng.nextInt(6);
    }
}
