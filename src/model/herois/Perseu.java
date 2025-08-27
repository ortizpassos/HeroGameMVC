package model.herois;

import model.Heroi;
import java.util.Random;

public class Perseu extends Heroi {
    private Random rng = new Random();

    public Perseu() { super("Perseu", 100, 18, 10); }

    @Override
    public int atacar() {
        System.out.println("⚔️ Perseu ataca com a espada divina!");
        return getAtaque() + rng.nextInt(12);
    }
}
