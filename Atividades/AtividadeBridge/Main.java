import controller.NotificacaoController;
import view.NotificacaoView;

public class Main {
    public static void main(String[] args) {
        NotificacaoView view = new NotificacaoView();
        NotificacaoController controller = new NotificacaoController(view);
        controller.iniciar();
    }
}
