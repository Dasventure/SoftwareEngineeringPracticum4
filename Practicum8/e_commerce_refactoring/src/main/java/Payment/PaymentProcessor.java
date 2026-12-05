package Payment;

import Payment.Method.Offline;
import Payment.Method.PaymentMethod;

public class PaymentProcessor {
	private final ExternalPayments m_externalPayments;

	public PaymentProcessor(ExternalPayments externalPayment) {
		m_externalPayments = externalPayment;
	}
	
	public boolean pay(Payment payment) {
		boolean success = true;
		payment.setState(PaymentState.OPEN);

		PaymentMethod method = payment.getMethod();

		if (!(method instanceof Offline)) {
			payment.setAmount(payment.getAmount() + method.getCost());
			if (method.pay(payment, m_externalPayments)) {
				payment.setState(PaymentState.SUCCEED);
			} else {
				payment.setState(PaymentState.FAILED);
			}
		}

		return success;
	}
	
	public void setOfflinePayed(Payment payment) {
		if (payment.getMethod() instanceof Offline) {
			payment.setState(PaymentState.SUCCEED);
		}
	}
	
	public void cancelPayment(Payment payment) {
		payment.setState(PaymentState.ABORTED);
	}
	
	public PaymentState getPaymentState(Payment payment) {
		return payment.getState();
	}
}
