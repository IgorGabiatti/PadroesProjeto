package loja.model;

import java.math.BigDecimal;
import loja.model.visitor.ProdutoVisitor;

public class Vestuario extends Produto {
    private final String tamanho;
    private final String material;

    public Vestuario(String codigo, String nome, BigDecimal preco, String tamanho, String material) {
        super(codigo, nome, preco);
        this.tamanho = exigirTexto(tamanho, "tamanho");
        this.material = exigirTexto(material, "material");
    }

    @Override
    public <R> R aceitar(ProdutoVisitor<R> visitor) {
        return visitor.visitar(this);
    }

    public String getTamanho() { return tamanho; }
    public String getMaterial() { return material; }
}
