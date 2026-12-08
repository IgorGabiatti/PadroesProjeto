package pedidos.controller;

import pedidos.model.HistoricoPedido;
import pedidos.model.OperacaoInvalidaException;
import pedidos.model.Pedido;
import pedidos.model.RepositorioPedidos;
import pedidos.view.PedidoView;

import java.math.BigDecimal;
import java.util.NoSuchElementException;


public class PedidoController {
    private final RepositorioPedidos repositorio;
    private final PedidoView view;

    public PedidoController(RepositorioPedidos repositorio, PedidoView view) {
        this.repositorio = repositorio;
        this.view = view;
    }

    public void iniciar() {
        try {
            int opcao;
            while ((opcao = view.mostrarMenu()) != 0) {
                try {
                    tratar(opcao);
                } catch (OperacaoInvalidaException e) {
                    view.mostrarErro(e.getMessage());
                }
                view.aguardarContinuar();
            }
        } catch (NoSuchElementException e) {
            // Entrada encerrada (Ctrl+D / Ctrl+Z): apenas finaliza.
        }
        view.mostrarMensagem("Sistema encerrado.");
    }

    private void tratar(int opcao) {
        switch (opcao) {
            case 1:
                cadastrar();
                break;
            case 2:
                view.mostrarPedidos(repositorio.listar());
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                mudarSituacao(opcao);
                break;
            case 7:
                editar();
                break;
            case 8:
                desfazer();
                break;
            case 9:
                view.mostrarHistorico(selecionar().listarVersoes());
                break;
            default:
                view.mostrarErro("Opção inexistente.");
        }
    }

    private void cadastrar() {
        String cliente = view.lerTexto("Cliente: ");
        String descricao = view.lerTexto("Descrição dos produtos: ");
        BigDecimal valor = view.lerValor("Valor total: ");
        view.mostrarPedido(repositorio.cadastrar(cliente, descricao, valor));
    }

    private void mudarSituacao(int opcao) {
        HistoricoPedido registro = selecionar();
        Pedido pedido = registro.getPedido();
        Runnable alteracao;
        if (opcao == 3) {
            alteracao = pedido::pagar;
        } else if (opcao == 4) {
            alteracao = pedido::enviar;
        } else if (opcao == 5) {
            alteracao = pedido::entregar;
        } else {
            alteracao = pedido::cancelar;
        }
        registro.executar(alteracao);
        view.mostrarPedido(pedido);
    }

    private void editar() {
        HistoricoPedido registro = selecionar();
        Pedido pedido = registro.getPedido();
        pedido.validarEdicao(); // recusa antes de pedir os novos dados
        String cliente = view.lerTexto("Novo cliente: ");
        String descricao = view.lerTexto("Nova descrição: ");
        BigDecimal valor = view.lerValor("Novo valor total: ");
        registro.executar(() -> pedido.editar(cliente, descricao, valor));
        view.mostrarPedido(pedido);
    }

    private void desfazer() {
        HistoricoPedido registro = selecionar();
        registro.desfazer();
        view.mostrarMensagem("Última alteração desfeita.");
        view.mostrarPedido(registro.getPedido());
    }

    private HistoricoPedido selecionar() {
        return repositorio.buscar(view.lerInteiro("Número do pedido: "));
    }
}