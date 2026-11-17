package model;

public class WhatsAppNotificacao implements CanalNotificacao {
    @Override
    public void enviar(String titulo, String mensagem) {
        System.out.println("[WHATSAPP] *" + titulo + "*");
        System.out.println("           " + mensagem);
    }
}
