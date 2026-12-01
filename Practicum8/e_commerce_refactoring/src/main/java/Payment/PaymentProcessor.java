package Payment;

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
		payment.setAmount(payment.getAmount() + method.getCost());

		checkExternalPayments(payment);

		return success;
	}
	
	public void setOfflinePayed(Payment payment) {
		if (payment.getMethod().getType() == "OFFLINE") {
			payment.setState(PaymentState.SUCCEED);
		}
	}
	
	public void cancelPayment(Payment payment) {
		payment.setState(PaymentState.ABORTED);
	}
	
	public PaymentState getPaymentState(Payment payment) {
		return payment.getState();
	}

	private void checkExternalPayments(Payment payment) {
		if (m_externalPayments.visaPayment(payment)) {
			payment.setState(PaymentState.SUCCEED);
		} else {
			payment.setState(PaymentState.FAILED);
		}
		if (m_externalPayments.mastercardPayment(payment)) {
			payment.setState(PaymentState.SUCCEED);
		} else {
			payment.setState(PaymentState.FAILED);
		}
		if (m_externalPayments.bancontactPayment(payment)) {
			payment.setState(PaymentState.SUCCEED);
		} else {
			payment.setState(PaymentState.FAILED);
		}
	}
}
