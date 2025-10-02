package Exercise1.Behavioral.Test_Case_1;

public class Main {
    public static void main(String[] args) {
        Checkout checkout = new Checkout();

        checkout.setPaymentMethod(new CreditCardPayment());
        checkout.checkout(250.0);

        checkout.setPaymentMethod(new PayPalPayment());
        checkout.checkout(100.0);

        checkout.setPaymentMethod(new UpiPayment());
        checkout.checkout(50.0);
}
}