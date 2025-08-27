package model.herois;

import model.Heroi;
import java.util.Random;

public class Hercules extends Heroi {
    private Random rng = new Random();

    public Hercules() { super("Hércules", 120, 20, 8); }

    @Override
    public int atacar() {
        System.out.println("🪓 Hércules usa sua força bruta!");
        return getAtaque() + rng.nextInt(10);
    }
}
