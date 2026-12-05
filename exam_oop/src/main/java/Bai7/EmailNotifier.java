package Bai7;

public class EmailNotifier extends Notifier {

    @Override
    public void send(String message) {
        System.out.println("Email " + message);
    }

}
