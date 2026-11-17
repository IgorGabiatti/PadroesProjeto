package view;

import java.util.Scanner;

/**
 * View: toda a interação com o usuário (menus, leitura e exibição de textos).
 */
public class FlorestaView {
    private final Scanner scanner = new Scanner(System.in);

    public int menuPrincipal() {
        System.out.println("\n===== FLORESTA 2D =====");
        System.out.println("1 - Executar demonstração (15 árvores)");
        System.out.println("2 - Plantar árvore personalizada");
        System.out.println("3 - Desenhar floresta");
        System.out.println("4 - Mostrar estatísticas");
        System.out.println("0 - Sair");
        return lerInteiro("Opção: ");
    }

    public int menuEspecie() {
        System.out.println("\nEspécie:");
        System.out.println("1 - Pinheiro");
        System.out.println("2 - Carvalho");
        System.out.println("3 - Palmeira");
        return lerInteiro("Espécie: ");
    }

    public int lerInteiro(String texto) {
        System.out.print(texto);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void exibirCabecalho(String texto) {
        System.out.println("\n=== " + texto + " ===");
    }

    public void exibirMensagem(String texto) {
        System.out.println(texto);
    }

    public void exibirEstatisticas(int totalArvores, int totalTipos) {
        System.out.println("\nQuantidade total de árvores criadas: " + totalArvores);
        System.out.println("Quantidade de objetos TipoArvore criados: " + totalTipos);
    }
}
