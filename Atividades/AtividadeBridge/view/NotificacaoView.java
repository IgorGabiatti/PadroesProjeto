package view;

import java.util.Scanner;

/**
 * View: toda a interação com o usuário (menus, leitura e exibição de textos).
 */
public class NotificacaoView {
    private final Scanner scanner = new Scanner(System.in);

    public int menuPrincipal() {
        System.out.println("\n===== SISTEMA DE NOTIFICAÇÕES =====");
        System.out.println("1 - Executar demonstração");
        System.out.println("2 - Enviar notificação personalizada");
        System.out.println("0 - Sair");
        return lerInteiro("Opção: ");
    }

    public int menuTipo() {
        System.out.println("\nTipo de notificação:");
        System.out.println("1 - Comum");
        System.out.println("2 - Urgente");
        System.out.println("3 - Promocional");
        return lerInteiro("Tipo: ");
    }

    public int menuCanal() {
        System.out.println("\nCanal de envio:");
        System.out.println("1 - E-mail");
        System.out.println("2 - SMS");
        System.out.println("3 - Aplicativo");
        System.out.println("4 - WhatsApp");
        return lerInteiro("Canal: ");
    }

    public String lerMensagem() {
        System.out.print("Mensagem: ");
        return scanner.nextLine();
    }

    public void exibirCabecalho(String texto) {
        System.out.println("\n=== " + texto + " ===");
    }

    public void exibirMensagem(String texto) {
        System.out.println(texto);
    }

    private int lerInteiro(String texto) {
        System.out.print(texto);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
