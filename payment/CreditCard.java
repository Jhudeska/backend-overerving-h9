package payment;

class CreditCard extends PaymentMethod {
    String cardNumber;
    String customerName;

    public CreditCard() {
    }

    public CreditCard(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public CreditCard(String cardNumber, String customerName) {
        this.cardNumber = cardNumber;
        this.customerName = customerName;
    }

    public String getNumberOnCard(String cardNo){
        return cardNo;
    }

    public void setNumber(String cardNo){
        if( cardNo == null){
            cardNo += cardNo;
        }

        System.out.println("Creditcard Number is: " + cardNo);
    }
}