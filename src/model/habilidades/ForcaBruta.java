package model.habilidades;

public class ForcaBruta implements Habilidade {
    @Override
    public int usar() { return 20; }

    @Override
    public String getNome() { return "Força Bruta"; }
}
