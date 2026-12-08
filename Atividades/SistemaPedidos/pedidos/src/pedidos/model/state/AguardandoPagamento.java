package pedidos.model.state;

public class AguardandoPagamento implements EstadoPedido {
    @Override
    public String getNome() {
        return "Aguardando pagamento";
    }

    @Override
    public EstadoPedido pagar() {
        return new Pago();
    }

    @Override
    public EstadoPedido cancelar() {
        return new Cancelado();
    }

    @Override
    public void validarEdicao() {
        // Edição permitida: nenhum pagamento foi feito ainda.
    }

    @Override
    public String motivoRecusa() {
        return "o pagamento ainda não foi confirmado.";
    }
}
