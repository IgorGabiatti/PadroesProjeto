package pedidos.model.state;

import pedidos.model.OperacaoInvalidaException;


public interface EstadoPedido {
    String getNome();

    default EstadoPedido pagar() {
        throw recusar("pagar");
    }

    default EstadoPedido enviar() {
        throw recusar("enviar");
    }

    default EstadoPedido entregar() {
        throw recusar("entregar");
    }

    default EstadoPedido cancelar() {
        throw recusar("cancelar");
    }

    /** Verifica se os dados do pedido ainda podem ser editados. */
    default void validarEdicao() {
        throw recusar("editar");
    }

    /** Explica por que a operação não é permitida nesta situação. */
    String motivoRecusa();

    private OperacaoInvalidaException recusar(String operacao) {
        return new OperacaoInvalidaException("Não é possível " + operacao
                + " um pedido na situação \"" + getNome() + "\": " + motivoRecusa());
    }
}
