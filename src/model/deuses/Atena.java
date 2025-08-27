package model.deuses;

import model.Deus;
import java.util.Random;

public class Atena extends Deus {
    private Random rng = new Random();

    public Atena() { super("Atena", 120, 24, 9); }

    @Override
    public int atacar() {
        System.out.println("🛡️ Atena usa sua lança sagrada!");
        return getAtaque() + rng.nextInt(12);
    }
}
