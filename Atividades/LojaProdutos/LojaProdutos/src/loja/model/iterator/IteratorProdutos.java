package loja.model.iterator;

import loja.model.Produto;


public interface IteratorProdutos {
    boolean temProximo();

    Produto proximo();
}
