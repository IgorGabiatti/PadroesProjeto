package pedidos.model;

import pedidos.model.state.AguardandoPagamento;
import pedidos.model.state.EstadoPedido;

import java.math.BigDecimal;


public class Pedido {
    private final int numero;
    private String cliente;
    private String descricao;
    private BigDecimal valorTotal;
    private EstadoPedido estado;

    public Pedido(int numero, String cliente, String descricao, BigDecimal valorTotal) {
        validarDados(cliente, descricao, valorTotal);
        this.numero = numero;
        this.cliente = cliente.trim();
        this.descricao = descricao.trim();
        this.valorTotal = valorTotal;
        this.estado = new AguardandoPagamento();
    }



    public void pagar() {
        estado = estado.pagar();
    }

    public void enviar() {
        estado = estado.enviar();
    }

    public void entregar() {
        estado = estado.entregar();
    }

    public void cancelar() {
        estado = estado.cancelar();
    }

    public void editar(String cliente, String descricao, BigDecimal valorTotal) {
        estado.validarEdicao();
        validarDados(cliente, descricao, valorTotal);
        this.cliente = cliente.trim();
        this.descricao = descricao.trim();
        this.valorTotal = valorTotal;
    }

    public void validarEdicao() {
        estado.validarEdicao();
    }



    public Memento criarMemento() {
        return new Memento(this);
    }

    public void restaurar(Memento memento) {
        if (memento.numero != numero) {
            throw new OperacaoInvalidaException("Esta versão pertence a outro pedido.");
        }
        cliente = memento.cliente;
        descricao = memento.descricao;
        valorTotal = memento.valorTotal;
        estado = memento.estado;
    }


    public static final class Memento {
        private final int numero;
        private final String cliente;
        private final String descricao;
        private final BigDecimal valorTotal;
        private final EstadoPedido estado;

        private Memento(Pedido pedido) {
            numero = pedido.numero;
            cliente = pedido.cliente;
            descricao = pedido.descricao;
            valorTotal = pedido.valorTotal;
            estado = pedido.estado;
        }


        public String getResumo() {
            return estado.getNome() + " | " + cliente + " | " + descricao + " | R$ " + valorTotal;
        }
    }

    private static void validarDados(String cliente, String descricao, BigDecimal valorTotal) {
        if (cliente == null || cliente.isBlank()) {
            throw new OperacaoInvalidaException("O nome do cliente é obrigatório.");
        }
        if (descricao == null || descricao.isBlank()) {
            throw new OperacaoInvalidaException("A descrição dos produtos é obrigatória.");
        }
        if (valorTotal == null || valorTotal.signum() <= 0) {
            throw new OperacaoInvalidaException("O valor total deve ser maior que zero.");
        }
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public String getSituacao() {
        return estado.getNome();
    }
}
