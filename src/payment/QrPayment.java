package payment;

public class QrPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via QR code.");
    }
}
