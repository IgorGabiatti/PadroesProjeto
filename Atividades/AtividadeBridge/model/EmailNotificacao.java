package model;

public class EmailNotificacao implements CanalNotificacao {
    @Override
    public void enviar(String titulo, String mensagem) {
        System.out.println("[E-MAIL] Assunto: " + titulo);
        System.out.println("         Corpo: " + mensagem);
    }
}
