package Payment.Method;

public class Bancontact extends PaymentMethod {
    private static double m_cost_bancontact = 0.1;

    public Bancontact(String type) {
        super(type);
    }

    @Override
    public double getCost() {
        return m_cost_bancontact;
    }
}
