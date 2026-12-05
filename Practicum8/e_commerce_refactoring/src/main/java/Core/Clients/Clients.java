package Core.Clients;

import java.util.HashMap;

/**
 * Class that keeps track of all registered clients
 */
public class Clients {

	// Refactoring: Encapsulate Field - https://refactoring.guru/encapsulate-field
	// Both fields had package-private access, so any class in Core.Clients could change them
	// directly. They are now private and only reachable through the methods of this class.
	private HashMap<String, RegisteredClient> m_clients;
	private HashMap<Integer, Client> m_all_clients;

	/**
	 * Constructor
	 */
	public Clients() {
		m_clients = new HashMap<String, RegisteredClient>();
		m_all_clients = new HashMap<Integer, Client>();
	}

	/**
	 * Add a new registered user to the system
	 *
	 * @param client	New client to add
	 * @param username	Username used for login
	 */
	// Refactoring: Rename Method - https://refactoring.guru/rename-method
	// Renamed from AddRegisteredClient: Java method names start with a lowercase letter.
	public void addRegisteredClient(RegisteredClient client, String username) {
		// BUG (not fixed on purpose, refactoring must not change behaviour): the client is not added
		// to m_all_clients, so getClient(cid) never finds registered clients.
		m_clients.put(username, client);
	}

	/**
	 * Add an unregistered client to the system
	 *
	 * @param client	New client to add
	 */
	// Refactoring: Rename Method - https://refactoring.guru/rename-method
	// Renamed from AddUnregisteredClient: Java method names start with a lowercase letter.
	public void addUnregisteredClient(UnregisteredClient client) {
		m_all_clients.put(client.ID(), client);
	}

	/**
	 * Return the client that matches the given client ID
	 *
	 * @param cid	The client's ID
	 * @return	Client
	 */
	public Client getClient(int cid) {
		return m_all_clients.get(cid);
	}

	/**
	 * Get the client that is linked to the given username and password.
	 *
	 * @param username	Username
	 * @param password	Entered password, used for checking with stored hashed password
	 * @return	Client if username and password are correct. Null otherwise
	 */
	public Client getRegisteredClient(String username, String password) {
		// Refactoring: Consolidate Conditional Expression
		// https://refactoring.guru/consolidate-conditional-expression
		// The two nested conditions (username exists, password is correct) lead to the same result,
		// so they are joined into one condition.
		if (m_clients.containsKey(username) && m_clients.get(username).checkPassword(password)) {
			return m_clients.get(username);
		}
		// Refactoring: Consolidate Duplicate Conditional Fragments
		// https://refactoring.guru/consolidate-duplicate-conditional-fragments
		// The same message and "return null" were repeated in both else branches; they now appear once.
		System.out.println("Combination Username-Password does not occur in our database");
		return null;
	}

}
