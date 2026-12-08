package loja.model;

import java.util.ArrayList;
import java.util.List;
import loja.model.iterator.CatalogoIterator;
import loja.model.iterator.ColecaoProdutos;
import loja.model.iterator.IteratorProdutos;


public class CatalogoProdutos implements ColecaoProdutos {
    private final List<Produto> produtos = new ArrayList<>();

    public void adicionar(Produto produto) {
        if (existeCodigo(produto.getCodigo())) {
            throw new IllegalArgumentException("Já existe um produto com o código " + produto.getCodigo() + ".");
        }
        produtos.add(produto);
    }

    public boolean existeCodigo(String codigo) {
        IteratorProdutos iterator = criarIterator();
        while (iterator.temProximo()) {
            if (iterator.proximo().getCodigo().equalsIgnoreCase(codigo.trim())) {
                return true;
            }
        }
        return false;
    }

    public boolean estaVazio() {
        return produtos.isEmpty();
    }

    @Override
    public IteratorProdutos criarIterator() {
        return new CatalogoIterator(produtos);
    }
}
