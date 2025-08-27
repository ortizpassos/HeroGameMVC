package model.deuses;

import model.Deus;
import java.util.Random;

public class Hades extends Deus {
    private Random rng = new Random();

    public Hades() { super("Hades", 100, 20, 7); }

    @Override
    public int atacar() {
        System.out.println("💀 Hades invoca almas sombrias!");
        return getAtaque() + rng.nextInt(8);
    }
}
