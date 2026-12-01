package Payment.Method;

public class Visa extends PaymentMethod {
    private static double m_cost_visa = 0.25;

    public Visa(String type) {
        super(type);
    }

    @Override
    public double getCost() {
        return m_cost_visa;
    }
}
