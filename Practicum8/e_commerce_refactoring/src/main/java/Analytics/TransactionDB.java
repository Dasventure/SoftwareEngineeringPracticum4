package Analytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;

import Core.Catalog;
import Core.Item;
import Core.Order;
import Core.Orders;

public class TransactionDB {
	private HashMap<Integer, ArrayList<Integer>> m_tidlist;

	public TransactionDB(Catalog catalog, Orders orders) throws Exception {
		m_tidlist = new HashMap<Integer, ArrayList<Integer>>();

		for(int item_id : catalog.getAllIDs()) {
			// BUG (not fixed on purpose, refactoring must not change behaviour): because the Item
			// constructor never sets the ID, getItemByID(item_id).ID() is always 0 instead of item_id.
			m_tidlist.put(catalog.getItemByID(item_id).ID(), new ArrayList<Integer>());
		}

		for (Order order : orders.getAllOrders()) {
			for (Item item : order.getItems().keySet()) {
				// Refactoring: Hide Delegate - https://refactoring.guru/hide-delegate
				// order.getClient().ID() is replaced by order.getClientID().
				int cid = order.getClientID();
				// Refactoring: Extract Variable - https://refactoring.guru/extract-variable
				// m_tidlist.get(item) was looked up twice.
				// BUG (not fixed on purpose, refactoring must not change behaviour): the map keys are
				// Integer item IDs, but the lookup uses the Item object. get() always returns null and
				// the next line throws a NullPointerException as soon as there is one ordered item.
				// The lookup should use item.ID().
				ArrayList<Integer> clients = m_tidlist.get(item);
				if (!clients.contains(cid))
					clients.add(cid);
			}
		}

		sortClientLists();
	}

	public Set<Integer> getIDs() {
		return m_tidlist.keySet();
	}

	// Refactoring: Separate Query from Modifier - https://refactoring.guru/separate-query-from-modifier
	// getClients() used to sort the stored list every time it was read. The sorting (the modifier)
	// was moved to sortClientLists(), which runs once at the end of the constructor, and
	// getClients() is now a plain query without side effects.
	public ArrayList<Integer> getClients(int item) {
		return m_tidlist.get(item);
	}

	private void sortClientLists() {
		for (ArrayList<Integer> clients : m_tidlist.values()) {
			Collections.sort(clients);
		}
	}
}
