package Core;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Item {
	private int m_iid;

	private String m_name;
	private String m_desc;
	private float m_price;
	private HashSet<String> m_category;

	/**
	 * Create new Item
	 *
	 * @param name
	 * @param desc
	 * @param price
	 */
	public Item(String name, String desc, float price) {
		// BUG (not fixed on purpose, refactoring must not change behaviour): the constructor ignores
		// all of its parameters. m_name, m_desc and m_category stay null, m_price stays 0 and
		// m_iid stays 0 for every item, so all items share ID 0 and every price is 0.
	}

	public int ID() {
		return m_iid;
	}

	public String name() {
		return m_name;
	}

	public String desc() {
		return m_desc;
	}

	public float price() {
		return m_price;
	}

	public HashSet<String> category() {
		return m_category;
	}

	// Refactoring: Move Method - https://refactoring.guru/move-method
	// Moved here from Catalog.filterCategories(), because it only uses this item's categories.
	// Refactoring: Substitute Algorithm - https://refactoring.guru/substitute-algorithm
	// Copying the set and calling retainAll() is replaced by Collections.disjoint().
	public boolean belongsToAny(Set<String> categories) {
		return !Collections.disjoint(m_category, categories);
	}
}
