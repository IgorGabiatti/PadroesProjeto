package loja.model.visitor;

import java.math.BigDecimal;


public record ItemRelatorio(String codigo, String nome, DetalhesProduto detalhes,
                            BigDecimal preco, BigDecimal imposto, BigDecimal desconto) {
}
