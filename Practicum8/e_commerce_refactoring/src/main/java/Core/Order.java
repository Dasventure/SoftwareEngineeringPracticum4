package Core;

import java.util.Map;

import Core.Clients.Client;

public class Order {
	private int m_oid;
	private static int m_next_id = 1;

	// Refactoring: Rename Method (applied to the enum) - https://refactoring.guru/rename-method
	// Order_Status was renamed to OrderStatus to follow Java naming conventions.
	private OrderStatus m_status = OrderStatus.STARTED;

	private Client m_client;
	// Refactoring: Encapsulate Collection - https://refactoring.guru/encapsulate-collection
	// Declared as Map, because Cart.contents() now returns a read-only Map view.
	private Map<Item, Integer> m_contents;


	/**
	 * Create a new Order from a User's Cart
	 */
	public Order(Cart cart, Client client) {
		m_oid = m_next_id;
		m_next_id++;

		m_client = client;
		// BUG (not fixed on purpose, refactoring must not change behaviour): the order does not copy
		// the cart. It keeps a live view of the cart's own map, so changing the cart after the order
		// was placed also changes the contents of that order.
		m_contents = cart.contents();
	}

	public Map<Item, Integer> getItems() {
		return m_contents;
	}

	public int ID() {
		return m_oid;
	}

	public Client getClient() {
		return m_client;
	}

	// Refactoring: Hide Delegate - https://refactoring.guru/hide-delegate
	// Callers such as TransactionDB used the chain order.getClient().ID(). This method hides the
	// Client delegate, so callers no longer depend on the structure of Client.
	public int getClientID() {
		return m_client.ID();
	}

	public OrderStatus getStatus() {
		return m_status;
	}

	public void setPayed() {
		if (m_status == OrderStatus.STARTED) {
			m_status = OrderStatus.PAYED;
		}
	}

	public void setDelivered() {
		if (m_status == OrderStatus.PAYED) {
			m_status = OrderStatus.DELIVERED;
		}
	}

	public boolean requestCancel() {
		if (m_status != OrderStatus.DELIVERED) {
			m_status = OrderStatus.CANCELED;
			return true;
		} else {
			return false;
		}
	}
}
