import controller.FlorestaController;
import view.FlorestaView;

public class Main {
    public static void main(String[] args) {
        FlorestaView view = new FlorestaView();
        FlorestaController controller = new FlorestaController(view);
        controller.iniciar();
    }
}

