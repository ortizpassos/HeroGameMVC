package model.deuses;

import model.Deus;
import java.util.Random;

public class Zeus extends Deus {
    private Random rng = new Random();

    public Zeus() { super("Zeus", 150, 28, 12); }

    @Override
    public int atacar() {
        System.out.println("⚡ Zeus lança um raio devastador!");
        return getAtaque() + rng.nextInt(15);
    }

    public int atacarDuplo() {
        System.out.println("⚡⚡ Zeus ataca duas vezes!");
        return atacar() + atacar();
    }
}
