package model.deuses;

import model.Deus;
import java.util.Random;

public class Ares extends Deus {
    private Random rng = new Random();

    public Ares() { super("Ares", 90, 18, 6); }

    @Override
    public int atacar() {
        System.out.println("🔥 Ares golpeia furiosamente!");
        return getAtaque() + rng.nextInt(6);
    }
}
