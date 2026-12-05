class Wallet {
    private double balance;
    Wallet(double balance) {
        this.balance = balance;
    }
    void addBonus(double amount) {
        balance += amount;
    }
    double getBalance() {
        return balance;
    }
}

public class addbonus {
    static void addBonus(Wallet wallet, double amount) {
        wallet.addBonus(amount);
    }
    public static void main(String[] args) {
        Wallet w = new Wallet(1000);
     addBonus(w, 500);
        System.out.println("Balance: " + w.getBalance());
    }
}
