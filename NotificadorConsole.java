public class NotificadorConsole implements Observador {
    @Override
    public void atualizar(String mensagem) {
        System.out.println("🔔 NOTIFICAÇÃO: " + mensagem);
    }
}