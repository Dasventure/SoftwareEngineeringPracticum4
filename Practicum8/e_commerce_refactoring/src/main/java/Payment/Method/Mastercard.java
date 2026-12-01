package Payment.Method;

public class Mastercard extends PaymentMethod {
    private static double m_cost_mastercard = 0.2;

    public Mastercard(String type) {
        super(type);
    }

    @Override
    public double getCost() {
        return m_cost_mastercard;
    }
}
