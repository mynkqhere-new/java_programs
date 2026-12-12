class UPI {
    public void pay(int amount) {
        System.out.println("Paid "  + amount + " via UPI");
    }
}

class Card {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " via Card");
    }
}

public class PaymentClassDemo {
    public static void main(String [] args) {
        UPI upi = new UPI();
        upi.pay(5000);
        Card card = new Card();
        card.pay(5000);

    }
}
