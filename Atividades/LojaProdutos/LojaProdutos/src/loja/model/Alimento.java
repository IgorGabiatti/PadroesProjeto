package loja.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import loja.model.visitor.ProdutoVisitor;

public class Alimento extends Produto {
    private final LocalDate validade;
    private final BigDecimal pesoKg;

    public Alimento(String codigo, String nome, BigDecimal preco, LocalDate validade, BigDecimal pesoKg) {
        super(codigo, nome, preco);
        this.validade = Objects.requireNonNull(validade, "A data de validade é obrigatória.");
        this.pesoKg = exigirPositivo(pesoKg, "peso");
    }

    @Override
    public <R> R aceitar(ProdutoVisitor<R> visitor) {
        return visitor.visitar(this);
    }

    public LocalDate getValidade() { return validade; }
    public BigDecimal getPesoKg() { return pesoKg; }
}
