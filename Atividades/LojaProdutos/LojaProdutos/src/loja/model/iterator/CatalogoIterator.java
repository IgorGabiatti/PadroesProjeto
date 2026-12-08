package loja.model.iterator;

import java.util.List;
import java.util.NoSuchElementException;
import loja.model.Produto;


public class CatalogoIterator implements IteratorProdutos {
    private final List<Produto> produtos;
    private int posicao = 0;

    public CatalogoIterator(List<Produto> produtos) {
        this.produtos = produtos;
    }

    @Override
    public boolean temProximo() {
        return posicao < produtos.size();
    }

    @Override
    public Produto proximo() {
        if (!temProximo()) {
            throw new NoSuchElementException("Não há mais produtos.");
        }
        return produtos.get(posicao++);
    }
}
