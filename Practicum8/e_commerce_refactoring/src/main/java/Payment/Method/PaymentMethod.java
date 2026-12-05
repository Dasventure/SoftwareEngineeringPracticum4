package Payment.Method;

import Payment.ExternalPayments;
import Payment.Payment;

public abstract class PaymentMethod {
    private final String m_type;

    public PaymentMethod(String type) {
        m_type = type;
    }

    public String getType() {
        return m_type;
    }

    public abstract double getCost();

    public abstract boolean pay(Payment payment, ExternalPayments externalPayments);
}
