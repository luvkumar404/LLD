package polymorphism.MethodOverridin;

public class MethodOverriding {
    public static void main(String[] args) {
        Payment payment;

        payment = new CreditCardPayment();
        payment.pay();

        payment = new PayPalPayment();
        payment.pay();
    }
}

class Payment {
    public void pay() {
        System.out.println("Paying with cash...");
    }
}

class CreditCardPayment extends Payment {
    @Override
    public void pay() {
        System.out.println("Paying with credit card...");
    }
}

class PayPalPayment extends Payment {
    @Override
    public void pay() {
        System.out.println("Paying with PayPal...");
    }
}





