package Core.Clients;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

import Core.Order;
import Core.OrderStatus;
import Core.Orders;

/**
 * Class representing a registered client
 *
 */
public class RegisteredClient extends Client {

	private byte[] m_password;

	private ArrayList<Integer> m_order_history;
	private MailingPreferences m_mailing_preferences;

	/**
	 * Constructor
	 *
	 * @param name	Client's name
	 * @param address	Client's address
	 * @param password	Client's password (plain-text, gets hashed in the function)
	 * @param mailing_preferences	Client's mail preferences
	 */
	public RegisteredClient(String name, Address address, String password, MailingPreferences mailing_preferences) {
		super(name, address);

		try {
			m_password = hash(password);
		} catch (NoSuchAlgorithmException e) {
			System.out.println("Something went wrong");
		}

		m_order_history = new ArrayList<Integer>();
		m_mailing_preferences = mailing_preferences;
	}

	/**
	 * Check if an entered password matches password from user
	 *
	 * @param password	Entered password
	 * @return	boolean
	 */
	public boolean checkPassword(String password) {
		try {
			// BUG (not fixed on purpose, refactoring must not change behaviour): equals() on byte[]
			// compares array references, not their contents, so this is always false and no client
			// can ever log in. Comparing the contents would fix it.
			if (m_password.equals(hash(password)))
				return true;
			else
				return false;

		} catch (NoSuchAlgorithmException e) {
			System.out.println("Something went wrong");
		}
		return false;
	}

	/**
	 * Update the user's password
	 *
	 * @param password	New password (plain-text)
	 */
	public void updatePassword(String password) {
		try {
			m_password = hash(password);
		} catch (NoSuchAlgorithmException e) {
			System.out.println("Something went wrong");
		}
	}

	// Refactoring: Extract Method - https://refactoring.guru/extract-method
	// The same SHA-256 hashing code was repeated in the constructor, checkPassword() and
	// updatePassword(). The exception is still handled by each caller, as before.
	private byte[] hash(String password) throws NoSuchAlgorithmException {
		MessageDigest digest = MessageDigest.getInstance("SHA-256");
		return digest.digest(password.getBytes());
	}

	/**
	 * Update the client's mail preferences
	 *
	 * @param preferences	The new preferences from the client
	 */
	public void updateMailPreferences(MailingPreferences preferences) {
		m_mailing_preferences = preferences;
	}

	/**
	 * Returns the mailing preferences from the client
	 *
	 * @return
	 */
	public MailingPreferences getMailPreferences() {
		return m_mailing_preferences;
	}

	/**
	 * Add orderID to the list of placed orders
	 *
	 * @param orderID	ID from new order
	 */
	public void addOrder(Integer orderID) {
		m_order_history.add(orderID);
	}

	/**
	 * Returns a list of orders containing all orders who are not yet delivered
	 *
	 * @param orders	Object representing all orders present in the system
	 * @return	List of Orders
	 */
	public ArrayList<Order> getOpenOrders(Orders orders) {
		return getOrdersWithStatus(orders, OrderStatus.STARTED);
	}

	/**
	 * Returns a list of orders containing all orders that have been delivered
	 *
	 * @param orders	Object representing all orders present in the system
	 * @return	List of Orders
	 */
	public ArrayList<Order> getDeliveredOrders(Orders orders) {
		return getOrdersWithStatus(orders, OrderStatus.DELIVERED);
	}

	// Refactoring: Parameterize Method - https://refactoring.guru/parameterize-method
	// getOpenOrders() and getDeliveredOrders() contained the same loop and only differed in the
	// status they filtered on. The loop now lives here and the status is a parameter.
	private ArrayList<Order> getOrdersWithStatus(Orders orders, OrderStatus status) {
		ArrayList<Order> result = new ArrayList<Order>();
		for (Integer oid : m_order_history) {
			if (orders.getOrderStatus(oid) == status)
				result.add(orders.getOrder(oid));
		}
		return result;
	}


}
