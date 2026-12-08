# Trabalho T2 - Iterator e Visitor (Java + MVC)

Sistema de gerenciamento de produtos de uma loja, executado no console. Requer JDK 17 ou superior.

## Como executar

Na pasta do projeto:

Linux / macOS:

    javac -encoding UTF-8 -d out $(find src -name "*.java")
    java -cp out loja.Main

Windows (PowerShell):

    javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
    java -cp out loja.Main

Em uma IDE (IntelliJ, Eclipse, NetBeans): marque `src` como pasta de código-fonte e execute `loja.Main`.

## Organização MVC

| Camada | Pacote | Responsabilidade |
|---|---|---|
| Model | `loja.model` (+ `iterator`, `visitor`) | Produtos, catálogo e regras de negócio |
| View | `loja.view` | Entrada e saída no console |
| Controller | `loja.controller` | Trata o menu e liga Model e View |

## Padrões de projeto

**Iterator**
- `IteratorProdutos`: interface do iterator
- `CatalogoIterator`: iterator concreto
- `ColecaoProdutos`: interface do agregado
- `CatalogoProdutos`: agregado concreto, que não expõe a lista interna

**Visitor**
- `ProdutoVisitor<R>`: interface do visitor
- `DetalhesVisitor`, `CalculadoraImposto`, `CalculadoraDesconto`, `RelatorioVisitor`: visitors concretos
- `Produto`: elemento, com o método `aceitar`
- `Eletronico`, `Alimento`, `Vestuario`: elementos concretos

**Integração** (`ProdutoController.percorrer`): o Iterator entrega um produto por vez e o produto aceita o Visitor.

    IteratorProdutos iterator = catalogo.criarIterator();
    while (iterator.temProximo()) {
        operacao.accept(iterator.proximo());   // ex.: produto.aceitar(visitor)
    }

## Como incluir uma nova operação (ex.: frete)

1. Criar `CalculadoraFrete implements ProdutoVisitor<BigDecimal>`, com os três métodos `visitar`.
2. Adicionar a opção no menu (View) e o tratamento no Controller.

Nenhuma classe de produto é modificada.

**Limitação do Visitor:** criar uma nova *categoria* de produto exige um novo método em `ProdutoVisitor`
e em todos os visitors. O padrão favorece novas operações, não novos tipos.

## Decisões adotadas

- Imposto e desconto são calculados separadamente, cada um sobre o preço original.
- "Aplicar descontos" mostra o preço com desconto, sem alterar o preço cadastrado.
- Garantia em meses e peso em kg (o enunciado não define as unidades).
- Valores monetários usam `BigDecimal`, com arredondamento para 2 casas (HALF_UP).
- Os dados ficam em memória e são perdidos ao sair.
