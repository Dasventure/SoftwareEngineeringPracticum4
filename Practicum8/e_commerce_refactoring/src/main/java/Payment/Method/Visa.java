package Payment.Method;

import Payment.Payment;
import Payment.ExternalPayments;

public class Visa extends PaymentMethod {
    private static double m_cost_visa = 0.25;

    public Visa() {
        super("VISA");
    }

    @Override
    public double getCost() {
        return m_cost_visa;
    }

    @Override
    public boolean pay(Payment payment, ExternalPayments externalPayments) {
        return externalPayments.visaPayment(payment);
    }
}
