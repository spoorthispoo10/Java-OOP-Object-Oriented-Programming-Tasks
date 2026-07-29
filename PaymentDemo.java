abstract class Payment {
    abstract void pay(double amount);
}

class CreditCardPayment extends Payment {
    void pay(double amount) {
        System.out.println("Payment of $" + amount +
                           " successful using Credit Card.");
    }
}

class DebitCardPayment extends Payment {
    void pay(double amount) {
        System.out.println("Payment of $" + amount +
                           " successful using Debit Card.");
    }
}

class UPIPayment extends Payment {
    void pay(double amount) {
        System.out.println("Payment of $" + amount +
                           " successful using UPI.");
    }
}

class NetBankingPayment extends Payment {
    void pay(double amount) {
        System.out.println("Payment of $" + amount +
                           " successful using Net Banking.");
    }
}

public class PaymentDemo {
    public static void main(String[] args) {

        Payment p;

        p = new CreditCardPayment();
        p.pay(1000);

        p = new DebitCardPayment();
        p.pay(2000);

        p = new UPIPayment();
        p.pay(500);

        p = new NetBankingPayment();
        p.pay(3000);
    }
}