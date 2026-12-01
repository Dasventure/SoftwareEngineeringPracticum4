package Payment.Method;

public abstract class PaymentMethod {
    private final String m_type;

    public PaymentMethod(String type) {
        m_type = type;
    }

    public String getType() {
        return m_type;
    }

    public double getCost() {
        return 0;
    }
}
