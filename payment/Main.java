package payment;

public class Main {
    public static void main(String[] args){

        //Maak een instantie van PayPal
        PayPal myPayPalAccount = new PayPal();

        // Raap de withdraw-methode aan om C100 af te schrijven

        myPayPalAccount.withdraw(100);
    }
}