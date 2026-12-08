package loja;

import loja.controller.ProdutoController;
import loja.model.CatalogoProdutos;
import loja.view.ProdutoView;


public class Main {
    public static void main(String[] args) {
        CatalogoProdutos catalogo = new CatalogoProdutos();
        ProdutoView view = new ProdutoView();
        new ProdutoController(catalogo, view).iniciar();
    }
}
