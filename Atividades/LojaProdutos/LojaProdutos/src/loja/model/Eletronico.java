package loja.model;

import java.math.BigDecimal;
import loja.model.visitor.ProdutoVisitor;

public class Eletronico extends Produto {
    private final String marca;
    private final int garantiaMeses;

    public Eletronico(String codigo, String nome, BigDecimal preco, String marca, int garantiaMeses) {
        super(codigo, nome, preco);
        if (garantiaMeses < 0) {
            throw new IllegalArgumentException("A garantia não pode ser negativa.");
        }
        this.marca = exigirTexto(marca, "marca");
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public <R> R aceitar(ProdutoVisitor<R> visitor) {
        return visitor.visitar(this);
    }

    public String getMarca() { return marca; }
    public int getGarantiaMeses() { return garantiaMeses; }
}
