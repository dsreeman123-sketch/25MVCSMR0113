package week2.programs;

class Bank {
    int amount;

    void deposit(int amount) {
        this.amount = amount;
    }

    void checkBalance() {
        System.out.println(amount);
    }
}

public class constructorExample {
    public static void main(String[] args) {

        Bank obj = new Bank();
        obj.deposit(1000);
        obj.checkBalance();
    }
}

