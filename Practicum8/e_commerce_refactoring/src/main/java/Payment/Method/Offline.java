package Payment.Method;

import Payment.Payment;
import Payment.ExternalPayments;

public class Offline extends PaymentMethod {

    public Offline() {
        super("OFFLINE");
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public boolean pay(Payment payment, ExternalPayments externalPayments) {
        return false;
    }
}
