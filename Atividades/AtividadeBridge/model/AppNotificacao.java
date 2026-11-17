package model;

public class AppNotificacao implements CanalNotificacao {
    @Override
    public void enviar(String titulo, String mensagem) {
        System.out.println("[APP] Push -> " + titulo);
        System.out.println("      " + mensagem);
    }
}
