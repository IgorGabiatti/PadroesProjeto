package controller;

import model.FabricaTipoArvore;
import model.Floresta;
import view.FlorestaView;

/**
 * Controller: recebe as escolhas da View e aciona o Model (Floresta e fábrica).
 */
public class FlorestaController {
    private final FlorestaView view;
    private final Floresta floresta = new Floresta();

    public FlorestaController(FlorestaView view) {
        this.view = view;
    }

    public void iniciar() {
        int opcao;
        do {
            opcao = view.menuPrincipal();
            switch (opcao) {
                case 1:
                    demonstracao();
                    break;
                case 2:
                    plantarPersonalizada();
                    break;
                case 3:
                    view.exibirCabecalho("Desenhando a floresta");
                    floresta.desenhar();
                    break;
                case 4:
                    mostrarEstatisticas();
                    break;
                case 0:
                    view.exibirMensagem("Encerrando...");
                    break;
                default:
                    view.exibirMensagem("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private boolean plantar(int x, int y, int especie) {
        switch (especie) {
            case 1:
                floresta.plantarArvore(x, y, "Pinheiro", "pinheiro.png", "Verde escuro");
                return true;
            case 2:
                floresta.plantarArvore(x, y, "Carvalho", "carvalho.png", "Verde");
                return true;
            case 3:
                floresta.plantarArvore(x, y, "Palmeira", "palmeira.png", "Verde claro");
                return true;
            default:
                return false;
        }
    }

    private void plantarPersonalizada() {
        int especie = view.menuEspecie();
        int x = view.lerInteiro("Posição X: ");
        int y = view.lerInteiro("Posição Y: ");

        if (plantar(x, y, especie)) {
            view.exibirMensagem("Árvore plantada em (" + x + ", " + y + ").");
        } else {
            view.exibirMensagem("Espécie inválida.");
        }
    }

    private void demonstracao() {
        for (int i = 0; i < 5; i++) {
            plantar(10 + i * 20, 15 + i * 5, 1);   // pinheiros
            plantar(200 + i * 18, 40 + i * 7, 2);  // carvalhos
            plantar(400 + i * 22, 80 + i * 9, 3);  // palmeiras
        }
        view.exibirCabecalho("Desenhando a floresta");
        floresta.desenhar();
        mostrarEstatisticas();
    }

    private void mostrarEstatisticas() {
        view.exibirEstatisticas(floresta.getQuantidadeArvores(),
                FabricaTipoArvore.getQuantidadeTipos());
    }
}
