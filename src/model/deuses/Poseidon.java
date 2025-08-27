package model.deuses;

import model.Deus;
import java.util.Random;

public class Poseidon extends Deus {
    private Random rng = new Random();

    public Poseidon() { super("Poseidon", 110, 22, 8); }

    @Override
    public int atacar() {
        System.out.println("🌊 Poseidon lança uma onda gigante!");
        return getAtaque() + rng.nextInt(10);
    }
}
