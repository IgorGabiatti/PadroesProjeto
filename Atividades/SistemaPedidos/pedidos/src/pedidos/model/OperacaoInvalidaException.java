package pedidos.model;


public class OperacaoInvalidaException extends RuntimeException {
    public OperacaoInvalidaException(String motivo) {
        super(motivo);
    }
}
