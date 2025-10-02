package Exercise1.Behavioral.Test_Case_1;

public class UpiPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using UPI.");
    }
}