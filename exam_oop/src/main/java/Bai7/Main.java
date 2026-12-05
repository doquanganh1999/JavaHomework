package Bai7;

public class Main {
    public static void main(String[] args) {
        Notifier[] channels = {
            new EmailNotifier(),
            new SmsNotifier()
        };
        broadcast(channels, "Lich hoc moi");
    }
    private static void broadcast(Notifier[] channels, String message){
        for(Notifier channel : channels){
            channel.send(message);
        }
    }
}
