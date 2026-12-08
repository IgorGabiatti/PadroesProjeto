package pedidos.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class RepositorioPedidos {
    private final Map<Integer, HistoricoPedido> registros = new LinkedHashMap<>();
    private int proximoNumero = 1;

    public Pedido cadastrar(String cliente, String descricao, BigDecimal valorTotal) {
        Pedido pedido = new Pedido(proximoNumero, cliente, descricao, valorTotal);
        registros.put(proximoNumero++, new HistoricoPedido(pedido));
        return pedido;
    }

    public HistoricoPedido buscar(int numero) {
        HistoricoPedido registro = registros.get(numero);
        if (registro == null) {
            throw new OperacaoInvalidaException("Pedido nº " + numero + " não encontrado.");
        }
        return registro;
    }

    public List<Pedido> listar() {
        List<Pedido> pedidos = new ArrayList<>();
        for (HistoricoPedido registro : registros.values()) {
            pedidos.add(registro.getPedido());
        }
        return pedidos;
    }
}
