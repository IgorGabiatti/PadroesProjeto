package loja.model.visitor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import loja.model.Alimento;
import loja.model.Eletronico;
import loja.model.Produto;
import loja.model.Vestuario;


public class CalculadoraDesconto implements ProdutoVisitor<BigDecimal> {
    private static final BigDecimal ELETRONICO = new BigDecimal("0.10");
    private static final BigDecimal ALIMENTO = new BigDecimal("0.05");
    private static final BigDecimal VESTUARIO = new BigDecimal("0.20");

    @Override
    public BigDecimal visitar(Eletronico eletronico) {
        return calcular(eletronico, ELETRONICO);
    }

    @Override
    public BigDecimal visitar(Alimento alimento) {
        return calcular(alimento, ALIMENTO);
    }

    @Override
    public BigDecimal visitar(Vestuario vestuario) {
        return calcular(vestuario, VESTUARIO);
    }

    private BigDecimal calcular(Produto produto, BigDecimal taxa) {
        return produto.getPreco().multiply(taxa).setScale(2, RoundingMode.HALF_UP);
    }
}
