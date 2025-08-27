import controller.GameController;
import model.personagem.Heroi;
import model.inimigos.Inimigo;
import model.habilidades.ForcaBruta;
import model.habilidades.RaioDivino;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        Heroi hercules = new Heroi("Hércules", 100, new ForcaBruta());
        Inimigo zeus = new Inimigo("Zeus", 120, new RaioDivino());
        ConsoleView view = new ConsoleView();

        GameController controller = new GameController(hercules, zeus, view);
        controller.iniciarBatalha();
    }
}
