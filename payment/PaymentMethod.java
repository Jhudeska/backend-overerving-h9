package payment;

public class PaymentMethod {
    private  int balance = 0;

    void withdraw(int amount){
        balance = balance - amount;
    }
}