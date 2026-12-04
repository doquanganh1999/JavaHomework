package Bai1;

public class Main {
    public static void main(String[] args) {
        Wallet wallet = new Wallet();
        System.out.println(wallet.topUp(200000));
        System.out.println(wallet.pay(80000));
        System.out.println(wallet.pay(150000));
        System.out.println(wallet.topUp(0));
        System.out.println(wallet.topUp(400000));
        System.out.println(wallet.getBalance());
    }
}
