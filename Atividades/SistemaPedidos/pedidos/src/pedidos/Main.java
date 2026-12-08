package pedidos;

import pedidos.controller.PedidoController;
import pedidos.model.RepositorioPedidos;
import pedidos.view.PedidoView;

public class Main {
    public static void main(String[] args) {
        new PedidoController(new RepositorioPedidos(), new PedidoView()).iniciar();
    }
}
