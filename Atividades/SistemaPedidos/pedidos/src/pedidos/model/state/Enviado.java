package pedidos.model.state;

public class Enviado implements EstadoPedido {
    @Override
    public String getNome() {
        return "Enviado";
    }

    @Override
    public EstadoPedido entregar() {
        return new Entregue();
    }

    @Override
    public String motivoRecusa() {
        return "o pedido já foi enviado; agora só pode ser entregue.";
    }
}
