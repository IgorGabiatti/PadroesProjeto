package model;

public class NotificacaoPromocional extends Notificacao {
    public NotificacaoPromocional(CanalNotificacao canal) {
        super(canal);
    }

    @Override
    public void enviar(String mensagem) {
        canal.enviar("[PROMOÇÃO] Oferta especial", mensagem + " Aproveite, por tempo limitado!");
    }
}
