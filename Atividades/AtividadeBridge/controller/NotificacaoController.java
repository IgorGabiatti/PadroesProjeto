package controller;

import model.AppNotificacao;
import model.CanalNotificacao;
import model.EmailNotificacao;
import model.Notificacao;
import model.NotificacaoComum;
import model.NotificacaoPromocional;
import model.NotificacaoUrgente;
import model.SmsNotificacao;
import model.WhatsAppNotificacao;
import view.NotificacaoView;


public class NotificacaoController {
    private final NotificacaoView view;

    private final CanalNotificacao email = new EmailNotificacao();
    private final CanalNotificacao sms = new SmsNotificacao();
    private final CanalNotificacao app = new AppNotificacao();
    private final CanalNotificacao whatsapp = new WhatsAppNotificacao(); // desafio

    public NotificacaoController(NotificacaoView view) {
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
                    enviarPersonalizada();
                    break;
                case 0:
                    view.exibirMensagem("Encerrando...");
                    break;
                default:
                    view.exibirMensagem("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private CanalNotificacao escolherCanal(int opcao) {
        switch (opcao) {
            case 1: return email;
            case 2: return sms;
            case 3: return app;
            case 4: return whatsapp;
            default: return null;
        }
    }

    private Notificacao criarNotificacao(int tipo, CanalNotificacao canal) {
        switch (tipo) {
            case 1: return new NotificacaoComum(canal);
            case 2: return new NotificacaoUrgente(canal);
            case 3: return new NotificacaoPromocional(canal);
            default: return null;
        }
    }

    private void enviarPersonalizada() {
        int tipo = view.menuTipo();
        int codigoCanal = view.menuCanal();

        CanalNotificacao canal = escolherCanal(codigoCanal);
        Notificacao notificacao = criarNotificacao(tipo, canal);

        if (canal == null || notificacao == null) {
            view.exibirMensagem("Tipo ou canal inválido.");
            return;
        }
        String mensagem = view.lerMensagem();
        view.exibirCabecalho("Enviando notificação");
        notificacao.enviar(mensagem);
    }

    private void disparar(String descricao, Notificacao notificacao, String mensagem) {
        view.exibirCabecalho(descricao);
        notificacao.enviar(mensagem);
    }

    private void demonstracao() {
        disparar("Notificação comum por e-mail",
                new NotificacaoComum(email), "Seu cadastro foi atualizado.");
        disparar("Notificação urgente por SMS",
                new NotificacaoUrgente(sms), "Servidor fora do ar.");
        disparar("Notificação promocional pelo aplicativo",
                new NotificacaoPromocional(app), "Todos os produtos com 30% de desconto.");
        disparar("Notificação urgente por e-mail",
                new NotificacaoUrgente(email), "Senha alterada em novo dispositivo.");

        view.exibirCabecalho("Desafio: novo canal WhatsApp, sem alterar os tipos");
        new NotificacaoComum(whatsapp).enviar("Seu pedido foi enviado.");
        new NotificacaoUrgente(whatsapp).enviar("Pagamento recusado.");
        new NotificacaoPromocional(whatsapp).enviar("Frete grátis hoje.");
    }
}
