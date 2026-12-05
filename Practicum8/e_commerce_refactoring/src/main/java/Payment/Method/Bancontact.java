package Payment.Method;

import Payment.Payment;
import Payment.ExternalPayments;

public class Bancontact extends PaymentMethod {
    private static double m_cost_bancontact = 0.1;

    public Bancontact() {
        super("BANCONTACT");
    }

    @Override
    public double getCost() {
        return m_cost_bancontact;
    }

    @Override
    public boolean pay(Payment payment, ExternalPayments externalPayments) {
        return externalPayments.bancontactPayment(payment);
    }
}
