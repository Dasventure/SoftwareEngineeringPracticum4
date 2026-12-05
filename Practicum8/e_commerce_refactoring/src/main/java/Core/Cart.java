package Core;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Cart {

	private HashMap<Item, Integer> m_contents;

	/**
	 * Create an empty cart (for a new session)
	 */
	public Cart() {
		m_contents = new HashMap<Item, Integer>();
	}


	/**
	 * Add an item with quantity to the cart
	 *
	 * @param item
	 * @param quantity
	 */
	public void addItem(Item item, int quantity) {
		// Refactoring: Consolidate Duplicate Conditional Fragments
		// https://refactoring.guru/consolidate-duplicate-conditional-fragments
		// Both branches of the former if/else called m_contents.put(item, ...). The only difference
		// was the starting quantity (current value or 0), so a single put() remains.
		m_contents.put(item, m_contents.getOrDefault(item, 0) + quantity);
	}


	/**
	 * Remove a quantity of an item from the Cart
	 *
	 * @param item
	 * @param quantity
	 */
	public void removeItem(Item item, int quantity) {
		// Refactoring: Consolidate Conditional Expression
		// https://refactoring.guru/consolidate-conditional-expression
		// Two nested if statements that lead to the same action are merged into one condition.
		if (m_contents.containsKey(item) && m_contents.get(item) >= quantity) {
			m_contents.put(item, m_contents.get(item) - quantity);
		}
	}


	// Refactoring: Encapsulate Collection - https://refactoring.guru/encapsulate-collection
	// The internal HashMap was returned directly, so any caller could change the cart contents
	// without going through addItem()/removeItem(). A read-only view is returned instead.
	public Map<Item, Integer> contents() {
		return Collections.unmodifiableMap(m_contents);
	}

	public double getTotalCost() {
		double cost = 0;
		for (Item i : m_contents.keySet()) {
			cost += i.price() * m_contents.get(i);
		}
		return cost;
	}

}
