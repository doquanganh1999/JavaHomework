package Bai1;

public class Wallet {
    private int balance;
    public int getBalance() {
        return balance;
    }
    public Wallet() {
        this.balance = 0;
    }

    public boolean topUp(int amount){
        if(amount<=0 || amount > 500000 - balance){
            return false;
        }
        balance += amount;
        return true;
    }
    
    public boolean pay(int amount){
        if(amount>balance) return false;
        balance-=amount;
        return true;
    }
}
