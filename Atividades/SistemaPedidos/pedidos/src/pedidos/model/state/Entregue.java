package pedidos.model.state;

public class Entregue implements EstadoPedido {
    @Override
    public String getNome() {
        return "Entregue";
    }

    @Override
    public String motivoRecusa() {
        return "o pedido já foi entregue e está finalizado.";
    }
}
