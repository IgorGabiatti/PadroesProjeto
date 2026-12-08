package pedidos.view;

import pedidos.model.Pedido;

import java.io.Console;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Scanner;


public class PedidoView {
    private final Scanner entrada;

    public PedidoView() {
        Console console = System.console();
        Charset charset = console != null ? console.charset() : Charset.defaultCharset();
        entrada = new Scanner(System.in, charset);
    }

    public int mostrarMenu() {
        System.out.println();
        System.out.println("===== GERENCIAMENTO DE PEDIDOS =====");
        System.out.println("1 - Cadastrar pedido");
        System.out.println("2 - Listar pedidos");
        System.out.println("3 - Pagar");
        System.out.println("4 - Enviar");
        System.out.println("5 - Entregar");
        System.out.println("6 - Cancelar");
        System.out.println("7 - Editar dados");
        System.out.println("8 - Desfazer última alteração");
        System.out.println("9 - Ver histórico");
        System.out.println("0 - Sair");
        return lerInteiro("Opção: ");
    }

    public String lerTexto(String rotulo) {
        System.out.print(rotulo);
        return entrada.nextLine().trim();
    }

    public int lerInteiro(String rotulo) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(rotulo));
            } catch (NumberFormatException e) {
                mostrarErro("Digite um número inteiro.");
            }
        }
    }



    public BigDecimal lerValor(String rotulo) {
        while (true) {
            String texto = lerTexto(rotulo);
            if (texto.contains(",")) {
                texto = texto.replace(".", "").replace(",", ".");
            }
            if (texto.matches("\\d{1,12}(\\.\\d{1,2})?")) {
                return new BigDecimal(texto).setScale(2);
            }
            mostrarErro("Valor inválido. Exemplo: 1500,50");
        }
    }

    public void mostrarPedido(Pedido p) {
        System.out.println("Pedido nº " + p.getNumero() + " [" + p.getSituacao() + "]");
        System.out.println("  Cliente:  " + p.getCliente());
        System.out.println("  Produtos: " + p.getDescricao());
        System.out.println("  Total:    R$ " + p.getValorTotal().toPlainString().replace('.', ','));
    }

    public void mostrarPedidos(List<Pedido> pedidos) {
        if (pedidos.isEmpty()) {
            mostrarMensagem("Nenhum pedido cadastrado.");
        }
        pedidos.forEach(this::mostrarPedido);
    }

    public void mostrarHistorico(List<String> versoes) {
        if (versoes.isEmpty()) {
            mostrarMensagem("Não há versões anteriores.");
            return;
        }
        mostrarMensagem("Versões anteriores (da mais recente para a mais antiga):");
        for (int i = 0; i < versoes.size(); i++) {
            System.out.println("  " + (i + 1) + ") " + versoes.get(i));
        }
    }

    public void aguardarContinuar() {
        System.out.println();
        System.out.print("Pressione ENTER para continuar...");
        entrada.nextLine();
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void mostrarErro(String mensagem) {
        System.out.println("[ERRO] " + mensagem);
    }
}
