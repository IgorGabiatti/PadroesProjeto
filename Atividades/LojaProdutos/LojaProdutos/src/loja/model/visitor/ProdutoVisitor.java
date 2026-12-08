package loja.model.visitor;

import loja.model.Alimento;
import loja.model.Eletronico;
import loja.model.Vestuario;


public interface ProdutoVisitor<R> {
    R visitar(Eletronico eletronico);

    R visitar(Alimento alimento);

    R visitar(Vestuario vestuario);
}
