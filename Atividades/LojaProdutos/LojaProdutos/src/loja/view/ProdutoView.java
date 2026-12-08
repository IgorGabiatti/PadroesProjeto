package loja.view;

import java.io.Console;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.util.Scanner;
import loja.model.Produto;
import loja.model.visitor.DetalhesProduto;
import loja.model.visitor.ItemRelatorio;


public class ProdutoView {
    private final Scanner scanner;

    public ProdutoView() {
        Console console = System.console();
        Charset charset = console != null ? console.charset() : Charset.defaultCharset();
        this.scanner = new Scanner(System.in, charset);
    }

    public void exibirMenu() {
        System.out.println();
        System.out.println("===== GERENCIAMENTO DE PRODUTOS =====");
        System.out.println("1 - Cadastrar eletrônico");
        System.out.println("2 - Cadastrar alimento");
        System.out.println("3 - Cadastrar vestuário");
        System.out.println("4 - Listar produtos");
        System.out.println("5 - Calcular impostos");
        System.out.println("6 - Aplicar descontos");
        System.out.println("7 - Gerar relatório");
        System.out.println("8 - Carregar produtos de exemplo");
        System.out.println("0 - Sair");
    }

    
    public String lerOpcao() {
        System.out.print("Opção: ");
        return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
    }

   
    public void aguardarContinuar() {
        System.out.println();
        System.out.print("Pressione Enter para continuar...");
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    public String lerTexto(String rotulo) {
        System.out.print(rotulo + ": ");
        if (!scanner.hasNextLine()) {
            throw new EntradaEncerradaException();
        }
        return scanner.nextLine().trim();
    }

    public void exibirTitulo(String titulo) {
        System.out.println();
        System.out.println("--- " + titulo + " ---");
    }

    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void exibirErro(String mensagem) {
        System.out.println("Erro: " + mensagem);
    }

    public void exibirProduto(Produto produto, DetalhesProduto detalhes) {
        System.out.println("[" + produto.getCodigo() + "] " + produto.getNome()
                + " (" + detalhes.categoria() + ") - " + moeda(produto.getPreco()));
        System.out.println("    " + detalhes.caracteristicas());
    }

    public void exibirImposto(Produto produto, BigDecimal imposto) {
        System.out.println("[" + produto.getCodigo() + "] " + produto.getNome()
                + " | Preço: " + moeda(produto.getPreco()) + " | Imposto: " + moeda(imposto));
    }

    public void exibirDesconto(Produto produto, BigDecimal desconto) {
        System.out.println("[" + produto.getCodigo() + "] " + produto.getNome()
                + " | Preço: " + moeda(produto.getPreco()) + " | Desconto: " + moeda(desconto)
                + " | Com desconto: " + moeda(produto.getPreco().subtract(desconto)));
    }

    public void exibirItemRelatorio(ItemRelatorio item) {
        System.out.println("Código:          " + item.codigo());
        System.out.println("Nome:            " + item.nome());
        System.out.println("Categoria:       " + item.detalhes().categoria());
        System.out.println("Características: " + item.detalhes().caracteristicas());
        System.out.println("Preço original:  " + moeda(item.preco()));
        System.out.println("Imposto:         " + moeda(item.imposto()));
        System.out.println("Desconto:        " + moeda(item.desconto()));
        System.out.println("----------------------------------------");
    }

    public String moeda(BigDecimal valor) {
        return "R$ " + valor.setScale(2, RoundingMode.HALF_UP).toPlainString().replace('.', ',');
    }
}
