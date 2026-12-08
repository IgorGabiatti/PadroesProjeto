package pedidos.model.state;

public class Cancelado implements EstadoPedido {
    @Override
    public String getNome() {
        return "Cancelado";
    }

    @Override
    public String motivoRecusa() {
        return "o pedido foi cancelado e está finalizado.";
    }
}
