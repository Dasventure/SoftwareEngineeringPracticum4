package Payment.Method;

import Payment.Payment;
import Payment.ExternalPayments;

public class Mastercard extends PaymentMethod {
    private static double m_cost_mastercard = 0.2;

    public Mastercard() {
        super("MASTERCARD");
    }

    @Override
    public double getCost() {
        return m_cost_mastercard;
    }

    @Override
    public boolean pay(Payment payment, ExternalPayments externalPayments) {
        return externalPayments.mastercardPayment(payment);
    }
}
