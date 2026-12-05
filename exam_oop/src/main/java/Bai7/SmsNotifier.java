package Bai7;

public class SmsNotifier extends Notifier {

    @Override
    public void send(String message) {
        System.out.println("SMS " + message);
    }

}
