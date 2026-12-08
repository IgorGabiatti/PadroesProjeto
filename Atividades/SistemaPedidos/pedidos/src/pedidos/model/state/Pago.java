package pedidos.model.state;

public class Pago implements EstadoPedido {
    @Override
    public String getNome() {
        return "Pago";
    }

    @Override
    public EstadoPedido enviar() {
        return new Enviado();
    }

    @Override
    public EstadoPedido cancelar() {
        return new Cancelado();
    }

    @Override
    public String motivoRecusa() {
        return "o pagamento já foi confirmado; o pedido só pode ser enviado ou cancelado.";
    }
}
