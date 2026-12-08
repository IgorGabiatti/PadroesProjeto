package pedidos.model;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;


public class HistoricoPedido {
    private final Pedido pedido;
    private final Deque<Pedido.Memento> versoes = new ArrayDeque<>();

    public HistoricoPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public void executar(Runnable alteracao) {
        Pedido.Memento anterior = pedido.criarMemento();
        alteracao.run();
        versoes.push(anterior);
    }

    public void desfazer() {
        if (versoes.isEmpty()) {
            throw new OperacaoInvalidaException("Não há versões anteriores para restaurar.");
        }
        pedido.restaurar(versoes.pop());
    }

    public List<String> listarVersoes() {
        List<String> resumos = new ArrayList<>();
        for (Pedido.Memento versao : versoes) {
            resumos.add(versao.getResumo());
        }
        return resumos;
    }

    public Pedido getPedido() {
        return pedido;
    }
}
