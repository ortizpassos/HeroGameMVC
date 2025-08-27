package controller;

import model.personagem.Heroi;
import model.inimigos.Inimigo;
import view.ConsoleView;

public class GameController {
    private Heroi heroi;
    private Inimigo inimigo;
    private ConsoleView view;

    public GameController(Heroi heroi, Inimigo inimigo, ConsoleView view) {
        this.heroi = heroi;
        this.inimigo = inimigo;
        this.view = view;
    }

    public void iniciarBatalha() {
        view.exibirMensagem("A batalha começou!");
        view.exibirMensagem(heroi.getNome() + " vs " + inimigo.getNome());
        heroi.atacar(inimigo);
        inimigo.atacar(heroi);
    }
}
