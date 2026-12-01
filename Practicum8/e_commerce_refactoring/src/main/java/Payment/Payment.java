package Payment;

import Core.Order;
import Payment.Method.PaymentMethod;

public class Payment {

	private PaymentState m_state;
	private double m_amount;
	private Order m_order;
	private PaymentMethod m_type;
	
	public Payment(double amount, Order order, PaymentMethod type) {
		m_amount = amount;
		m_order = order;
		m_type = type;
		m_state = PaymentState.STARTED;
	}

	public PaymentState getState() {
		return m_state;
	}
	public double getAmount() {
		return m_amount;
	}
	public Order getOrder() {
		return m_order;
	}
	public PaymentMethod getMethod() {
		return m_type;
	}
	public void setState(PaymentState state) {
		m_state = state;
	}
	public void setAmount(double amount) {
		m_amount = amount;
	}
	public void setOrder(Order order) {
		m_order = order;
	}
	public void setMethod(PaymentMethod type) {
		m_type = type;
	}
}
