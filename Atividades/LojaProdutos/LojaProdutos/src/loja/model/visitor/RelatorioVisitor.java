package loja.model.visitor;

import loja.model.Alimento;
import loja.model.Eletronico;
import loja.model.Produto;
import loja.model.Vestuario;


public class RelatorioVisitor implements ProdutoVisitor<ItemRelatorio> {
    private final DetalhesVisitor detalhes = new DetalhesVisitor();
    private final CalculadoraImposto imposto = new CalculadoraImposto();
    private final CalculadoraDesconto desconto = new CalculadoraDesconto();

    @Override
    public ItemRelatorio visitar(Eletronico eletronico) {
        return montar(eletronico);
    }

    @Override
    public ItemRelatorio visitar(Alimento alimento) {
        return montar(alimento);
    }

    @Override
    public ItemRelatorio visitar(Vestuario vestuario) {
        return montar(vestuario);
    }

    private ItemRelatorio montar(Produto produto) {
        return new ItemRelatorio(produto.getCodigo(), produto.getNome(), produto.aceitar(detalhes),
                produto.getPreco(), produto.aceitar(imposto), produto.aceitar(desconto));
    }
}
