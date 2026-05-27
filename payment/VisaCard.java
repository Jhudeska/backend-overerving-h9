package payment;

public class VisaCard extends CreditCard {


    public VisaCard(String cardNumber) {
        super(cardNumber);
    }

    public VisaCard(String cardNumber, String customerName) {
        super(cardNumber, customerName);
    }

    @Override
    public String toString() {
        return "VisaCard{" +
                "cardNumber='" + cardNumber + '\'' +
                ", customerName='" + customerName + '\'' +
                '}';
    }
}