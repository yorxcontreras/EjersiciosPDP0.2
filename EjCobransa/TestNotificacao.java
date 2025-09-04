public class TestNotificacao {
    public void testar() {
        NotificacaoFactory factoryEmail = new EmailFactory();
        Notificacao email = factoryEmail.criarNotificacao();
        email.enviar("Mensagem importante por email!");

        NotificacaoFactory factorySMS = new SMSFactory();
        Notificacao sms = factorySMS.criarNotificacao();
        sms.enviar("Mensagem importante por SMS!");

        NotificacaoFactory factoryPush = new PushFactory();
        Notificacao push = factoryPush.criarNotificacao();
        push.enviar("Mensagem importante por push!");
    }
}
