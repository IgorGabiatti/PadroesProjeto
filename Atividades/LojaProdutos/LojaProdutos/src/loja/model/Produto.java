package loja.model;

import java.math.BigDecimal;
import loja.model.visitor.ProdutoVisitor;


public abstract class Produto {
    private final String codigo;
    private final String nome;
    private final BigDecimal preco;

    protected Produto(String codigo, String nome, BigDecimal preco) {
        this.codigo = exigirTexto(codigo, "código");
        this.nome = exigirTexto(nome, "nome");
        this.preco = exigirPositivo(preco, "preço");
    }

    
    public abstract <R> R aceitar(ProdutoVisitor<R> visitor);

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }

    protected static String exigirTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O campo " + campo + " é obrigatório.");
        }
        return valor.trim();
    }

    protected static BigDecimal exigirPositivo(BigDecimal valor, String campo) {
        if (valor == null || valor.signum() <= 0) {
            throw new IllegalArgumentException("O campo " + campo + " deve ser maior que zero.");
        }
        return valor;
    }
}
