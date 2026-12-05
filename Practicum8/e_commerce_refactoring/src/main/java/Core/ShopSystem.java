package Core;

import java.util.HashMap;

import Core.Clients.Client;
import Core.Clients.Clients;

// Refactoring: Rename Method (applied to the class) - https://refactoring.guru/rename-method
// Renamed from System to ShopSystem. The old name hid java.lang.System, so any class in package
// Core that does "import Core.*" got "reference to System is ambiguous" on System.out.println().
public class ShopSystem {

	private Catalog m_catalog;
	private Orders m_orders;
	private Clients m_clients;

	private HashMap<Integer, Cart> m_carts;
	private HashMap<Integer, Client> m_logged_in_clients;

	public ShopSystem() {
		m_catalog = new Catalog();
		m_orders = new Orders();

		m_carts = new HashMap<Integer, Cart>();
		// BUG (not fixed on purpose, refactoring must not change behaviour): m_clients and
		// m_logged_in_clients are never initialised, so login() and orderCart(int) always throw
		// a NullPointerException.
	}

	public void newCart(int userID) {
		m_carts.put(userID, new Cart());
	}

	public void removeCart(int userID) {
		m_carts.remove(userID);
	}

	// Refactoring: Extract Method - https://refactoring.guru/extract-method
	// The overload with a default amount of 1 duplicated the full version. It now delegates to it,
	// so the logic lives in one place.
	public void addItemToCart(int userID, int itemID) {
		addItemToCart(userID, itemID, 1);
	}

	public void addItemToCart(int userID, int itemID, int amount) {
		getCart(userID).addItem(m_catalog.getItemByID(itemID), amount);
	}

	// Refactoring: Extract Method - https://refactoring.guru/extract-method
	// Same as addItemToCart(int, int): delegates to the full version with amount 1.
	public void removeItemFromCart(int userID, int itemID) {
		removeItemFromCart(userID, itemID, 1);
	}

	public void removeItemFromCart(int userID, int itemID, int amount) {
		getCart(userID).removeItem(m_catalog.getItemByID(itemID), amount);
	}

	public boolean login(int userID, String username, String password) {
		Client client = m_clients.getRegisteredClient(username, password);
		if (client == null)
			return false;
		m_logged_in_clients.put(userID, client);
		return true;
	}

	public void orderCart(int userID, Client client) {
		m_orders.addOrder(new Order(getCart(userID), client));
	}

	// Refactoring: Extract Method - https://refactoring.guru/extract-method
	// Delegates to orderCart(int, Client) with the logged-in client instead of duplicating it.
	public void orderCart(int userID) {
		orderCart(userID, m_logged_in_clients.get(userID));
	}

	// Refactoring: Extract Method - https://refactoring.guru/extract-method
	// The expression m_carts.get(userID) was repeated in six methods.
	private Cart getCart(int userID) {
		return m_carts.get(userID);
	}
}
