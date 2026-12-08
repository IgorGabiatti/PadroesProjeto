package loja.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.function.Consumer;
import loja.model.Alimento;
import loja.model.CatalogoProdutos;
import loja.model.Eletronico;
import loja.model.Produto;
import loja.model.Vestuario;
import loja.model.iterator.IteratorProdutos;
import loja.model.visitor.CalculadoraDesconto;
import loja.model.visitor.CalculadoraImposto;
import loja.model.visitor.DetalhesVisitor;
import loja.model.visitor.RelatorioVisitor;
import loja.view.EntradaEncerradaException;
import loja.view.ProdutoView;


public class ProdutoController {
    private static final DateTimeFormatter DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private final CatalogoProdutos catalogo;
    private final ProdutoView view;

    public ProdutoController(CatalogoProdutos catalogo, ProdutoView view) {
        this.catalogo = catalogo;
        this.view = view;
    }

    public void iniciar() {
        String opcao;
        do {
            view.exibirMenu();
            opcao = view.lerOpcao();
            if (opcao == null) {
                break;
            }
            try {
                executar(opcao);
            } catch (EntradaEncerradaException e) {
                break;
            } catch (IllegalArgumentException e) {
                view.exibirErro(e.getMessage());
            }
            if (!opcao.equals("0")) {
                view.aguardarContinuar();
            }
        } while (!opcao.equals("0"));
        view.exibirMensagem("Sistema encerrado.");
    }

    private void executar(String opcao) {
        switch (opcao) {
            case "1" -> cadastrarEletronico();
            case "2" -> cadastrarAlimento();
            case "3" -> cadastrarVestuario();
            case "4" -> listar();
            case "5" -> calcularImpostos();
            case "6" -> aplicarDescontos();
            case "7" -> gerarRelatorio();
            case "8" -> carregarExemplos();
            case "0" -> { }
            default -> view.exibirErro("Opção inválida.");
        }
    }

    // ---------- Cadastro ----------

    private void cadastrarEletronico() {
        view.exibirTitulo("Novo eletrônico");
        String codigo = lerCodigoNovo();
        String nome = lerObrigatorio("Nome");
        BigDecimal preco = lerDecimal("Preço (R$)", 2);
        String marca = lerObrigatorio("Marca");
        int garantia = lerInteiro("Garantia (meses)");
        salvar(new Eletronico(codigo, nome, preco, marca, garantia));
    }

    private void cadastrarAlimento() {
        view.exibirTitulo("Novo alimento");
        String codigo = lerCodigoNovo();
        String nome = lerObrigatorio("Nome");
        BigDecimal preco = lerDecimal("Preço (R$)", 2);
        LocalDate validade = lerData("Data de validade (dd/mm/aaaa)");
        BigDecimal peso = lerDecimal("Peso (kg)", 3);
        salvar(new Alimento(codigo, nome, preco, validade, peso));
    }

    private void cadastrarVestuario() {
        view.exibirTitulo("Novo vestuário");
        String codigo = lerCodigoNovo();
        String nome = lerObrigatorio("Nome");
        BigDecimal preco = lerDecimal("Preço (R$)", 2);
        String tamanho = lerObrigatorio("Tamanho");
        String material = lerObrigatorio("Material");
        salvar(new Vestuario(codigo, nome, preco, tamanho, material));
    }

    private void salvar(Produto produto) {
        catalogo.adicionar(produto);
        view.exibirMensagem("Produto cadastrado com sucesso.");
    }

    // ---------- Operações: Iterator percorre, Visitor opera ----------

    private void listar() {
        DetalhesVisitor visitor = new DetalhesVisitor();
        percorrer("Produtos cadastrados",
                produto -> view.exibirProduto(produto, produto.aceitar(visitor)));
    }

    private void calcularImpostos() {
        CalculadoraImposto visitor = new CalculadoraImposto();
        percorrer("Impostos",
                produto -> view.exibirImposto(produto, produto.aceitar(visitor)));
    }

    private void aplicarDescontos() {
        CalculadoraDesconto visitor = new CalculadoraDesconto();
        percorrer("Descontos",
                produto -> view.exibirDesconto(produto, produto.aceitar(visitor)));
    }

    private void gerarRelatorio() {
        RelatorioVisitor visitor = new RelatorioVisitor();
        percorrer("Relatório de produtos",
                produto -> view.exibirItemRelatorio(produto.aceitar(visitor)));
    }

    /** Ponto de integração dos dois padrões. */
    private void percorrer(String titulo, Consumer<Produto> operacao) {
        if (catalogo.estaVazio()) {
            view.exibirMensagem("Nenhum produto cadastrado.");
            return;
        }
        view.exibirTitulo(titulo);
        IteratorProdutos iterator = catalogo.criarIterator();
        while (iterator.temProximo()) {
            operacao.accept(iterator.proximo());
        }
    }

    private void carregarExemplos() {
        Produto[] exemplos = {
            new Eletronico("E01", "Notebook", new BigDecimal("3500.00"), "Dell", 12),
            new Alimento("A01", "Arroz", new BigDecimal("28.90"), LocalDate.of(2027, 6, 30), new BigDecimal("5")),
            new Vestuario("V01", "Camiseta", new BigDecimal("59.90"), "M", "Algodão")
        };
        int adicionados = 0;
        for (Produto produto : exemplos) {
            if (!catalogo.existeCodigo(produto.getCodigo())) {
                catalogo.adicionar(produto);
                adicionados++;
            }
        }
        view.exibirMensagem(adicionados + " produto(s) de exemplo carregado(s).");
    }

    // ---------- Leitura e conversão das entradas ----------

    private String lerCodigoNovo() {
        while (true) {
            String codigo = view.lerTexto("Código");
            if (codigo.isEmpty()) {
                view.exibirErro("O código é obrigatório.");
            } else if (catalogo.existeCodigo(codigo)) {
                view.exibirErro("Código já cadastrado.");
            } else {
                return codigo;
            }
        }
    }

    private String lerObrigatorio(String rotulo) {
        while (true) {
            String texto = view.lerTexto(rotulo);
            if (!texto.isEmpty()) {
                return texto;
            }
            view.exibirErro("Este campo é obrigatório.");
        }
    }

    /** Aceita "1234,56", "1.234,56" ou "1234.56". */
    private BigDecimal lerDecimal(String rotulo, int casas) {
        while (true) {
            String texto = view.lerTexto(rotulo);
            if (texto.contains(",")) {
                texto = texto.replace(".", "").replace(',', '.');
            }
            if (texto.matches("\\d{1,12}(\\.\\d{1," + casas + "})?")) {
                BigDecimal valor = new BigDecimal(texto);
                if (valor.signum() > 0) {
                    return valor;
                }
            }
            view.exibirErro("Informe um número maior que zero, com até " + casas + " casas decimais.");
        }
    }

    private int lerInteiro(String rotulo) {
        while (true) {
            String texto = view.lerTexto(rotulo);
            if (texto.matches("\\d{1,4}")) {
                return Integer.parseInt(texto);
            }
            view.exibirErro("Informe um número inteiro de 0 a 9999.");
        }
    }

    private LocalDate lerData(String rotulo) {
        while (true) {
            try {
                return LocalDate.parse(view.lerTexto(rotulo), DATA);
            } catch (DateTimeParseException e) {
                view.exibirErro("Data inválida. Use o formato dd/mm/aaaa.");
            }
        }
    }
}
