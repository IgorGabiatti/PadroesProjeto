import pedidos.model.HistoricoPedido;
import pedidos.model.OperacaoInvalidaException;
import pedidos.model.Pedido;
import pedidos.model.RepositorioPedidos;

import java.math.BigDecimal;


public class TestePedidos {
    private static int total = 0;

    public static void main(String[] args) {
        RepositorioPedidos repo = new RepositorioPedidos();
        Pedido p = repo.cadastrar("Ana", "Notebook", new BigDecimal("3500.00"));
        HistoricoPedido h = repo.buscar(p.getNumero());


        igual("Aguardando pagamento", p.getSituacao());
        h.executar(p::pagar);
        h.executar(p::enviar);
        h.desfazer();
        igual("Pago", p.getSituacao());
        h.desfazer();
        igual("Aguardando pagamento", p.getSituacao());
        recusa(h::desfazer);


        recusa(() -> h.executar(p::enviar));
        recusa(() -> h.executar(p::entregar));
        igual(0, h.listarVersoes().size());


        h.executar(() -> p.editar("Bia", "Monitor", new BigDecimal("900.00")));
        recusa(() -> h.executar(() -> p.editar("", "x", BigDecimal.ONE)));
        igual(1, h.listarVersoes().size());
        h.desfazer();
        igual("Ana", p.getCliente());
        igual("Notebook", p.getDescricao());
        igual(new BigDecimal("3500.00"), p.getValorTotal());


        h.executar(p::pagar);
        recusa(() -> h.executar(p::pagar));
        recusa(() -> h.executar(p::entregar));
        recusa(() -> h.executar(() -> p.editar("C", "D", BigDecimal.ONE)));
        h.executar(p::enviar);
        recusa(() -> h.executar(p::cancelar));
        recusa(() -> h.executar(p::pagar));
        recusa(() -> h.executar(p::enviar));
        h.executar(p::entregar);
        finalizado(h);
        h.desfazer();
        igual("Enviado", p.getSituacao());
        h.executar(p::entregar); // regras restauradas
        igual("Entregue", p.getSituacao());


        for (boolean pagarAntes : new boolean[] {false, true}) {
            Pedido c = repo.cadastrar("Caio", "Mouse", BigDecimal.TEN);
            HistoricoPedido hc = repo.buscar(c.getNumero());
            if (pagarAntes) {
                hc.executar(c::pagar);
            }
            hc.executar(c::cancelar);
            igual("Cancelado", c.getSituacao());
            finalizado(hc);
            hc.desfazer();
            igual(pagarAntes ? "Pago" : "Aguardando pagamento", c.getSituacao());
        }
        System.out.println("OK: " + total + " verificações passaram.");
    }

    private static void finalizado(HistoricoPedido h) {
        Pedido p = h.getPedido();
        int antes = h.listarVersoes().size();
        recusa(() -> h.executar(p::pagar));
        recusa(() -> h.executar(p::enviar));
        recusa(() -> h.executar(p::entregar));
        recusa(() -> h.executar(p::cancelar));
        recusa(() -> h.executar(() -> p.editar("C", "D", BigDecimal.ONE)));
        igual(antes, h.listarVersoes().size());
    }

    private static void igual(Object esperado, Object obtido) {
        total++;
        if (!esperado.equals(obtido)) {
            throw new AssertionError("Esperado " + esperado + ", obtido " + obtido);
        }
    }

    private static void recusa(Runnable operacao) {
        total++;
        try {
            operacao.run();
        } catch (OperacaoInvalidaException e) {
            return;
        }
        throw new AssertionError("A operação deveria ter sido recusada.");
    }
}
