package model.herois;

import model.Heroi;
import java.util.Random;

public class Aquiles extends Heroi {
    private Random rng = new Random();

    public Aquiles() { super("Aquiles", 110, 22, 6); }

    @Override
    public int atacar() {
        System.out.println("🏹 Aquiles ataca rapidamente!");
        return getAtaque() + rng.nextInt(8);
    }
}
