package payment;

public class PaymentMethod {
    private  int balance = 0;

    public PaymentMethod() {
        System.out.println("Run Constructor");
    }

    public PaymentMethod(int balance) {
        this.balance = balance;
    }



    void withdraw(int amount){
        balance = balance - amount;
    }
}