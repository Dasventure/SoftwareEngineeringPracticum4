package Analytics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import Core.Catalog;


public class Eclat {

	private TransactionDB m_db;
	private Catalog m_catalog;
	
	private ArrayList<ArrayList<Set<Integer>>> m_found_itemsets;
	private HashMap<Set<Integer>, ArrayList<Integer>> m_itemsets;
	
	public Eclat(TransactionDB db, Catalog catalog) {
		m_db = db;
		m_catalog = catalog;
	}

	// Refactoring: Extract Method - https://refactoring.guru/extract-method
	// The long method was split: the first pass is now findFrequentSingleItems() and every
	// following pass is findNextLevel().
	// Refactoring: Remove Control Flag - https://refactoring.guru/remove-control-flag
	// The boolean flag "found" always meant "the level just built is not empty", so the loop now
	// checks the level itself. do-while keeps the original behaviour: at least one extra pass is
	// always made and an empty level is added at the end.
	public ArrayList<ArrayList<Set<Integer>>> calculate(int min_sup) {
		m_found_itemsets = new ArrayList<ArrayList<Set<Integer>>>();
		m_itemsets = new HashMap<Set<Integer>, ArrayList<Integer>>();

		System.out.println("ECLAT: First iteration");
		ArrayList<Set<Integer>> level = findFrequentSingleItems(min_sup);
		m_found_itemsets.add(level);

		do {
			System.out.println("ECLAT: " + (m_found_itemsets.size() + 1) + "-th iteration");
			level = findNextLevel(level, min_sup);
			m_found_itemsets.add(level);
		} while (!level.isEmpty());

		return m_found_itemsets;
	}

	// Refactoring: Extract Method - https://refactoring.guru/extract-method
	// Add all single items with support above min_sup.
	private ArrayList<Set<Integer>> findFrequentSingleItems(int min_sup) {
		ArrayList<Set<Integer>> level = new ArrayList<Set<Integer>>();
		for (int item : m_db.getIDs()) {
			// Refactoring: Extract Variable - https://refactoring.guru/extract-variable
			// m_db.getClients(item) was called twice for the same item.
			ArrayList<Integer> tidlist = m_db.getClients(item);
			if (tidlist.size() >= min_sup) {
				Set<Integer> itemset = new HashSet<Integer>();
				itemset.add(item);
				level.add(itemset);
				m_itemsets.put(itemset, tidlist);
			}
		}
		return level;
	}

	// Refactoring: Extract Method - https://refactoring.guru/extract-method
	// Builds the itemsets of the next size by joining compatible itemsets of the previous level.
	private ArrayList<Set<Integer>> findNextLevel(ArrayList<Set<Integer>> prev_iter_itemsets, int min_sup) {
		ArrayList<Set<Integer>> next_level = new ArrayList<Set<Integer>>();
		for (int idx1 = 0; idx1 < prev_iter_itemsets.size(); idx1++) {
			for (int idx2 = idx1 + 1; idx2 < prev_iter_itemsets.size(); idx2++) {
				Set<Integer> itemset1 = prev_iter_itemsets.get(idx1);
				Set<Integer> itemset2 = prev_iter_itemsets.get(idx2);
				if (!itemset1.equals(itemset2) && compatible(itemset1, itemset2)) {
					ArrayList<Integer> new_tidlist = join(m_itemsets.get(itemset1), m_itemsets.get(itemset2));
					Set<Integer> joined = new HashSet<Integer>(itemset1);
					joined.addAll(itemset2);
					if (new_tidlist.size() >= min_sup && !m_itemsets.containsKey(joined)) {
						next_level.add(joined);
						m_itemsets.put(joined, new_tidlist);
					}
				}
			}
		}
		return next_level;
	}

	private boolean compatible(Set<Integer> itemset1, Set<Integer> itemset2) {
		if( itemset1.size() == 1 && itemset2.size() == 1) {
			return true;
		} else {
			HashSet<Integer> tmp = new HashSet<Integer>(itemset1);
			tmp.retainAll(itemset2);
			return tmp.size() == itemset1.size() - 1;
		}
	}

	private ArrayList<Integer> join(ArrayList<Integer> lst1, ArrayList<Integer> lst2) {
		int id1 = 0;
		int id2 = 0;
		ArrayList<Integer> joined = new ArrayList<Integer>();
		while(id1 < lst1.size() && id2 < lst2.size()) {
			// Refactoring: Extract Variable - https://refactoring.guru/extract-variable
			// lst1.get(id1) and lst2.get(id2) were repeated up to four times per pass; they now get
			// names. They stay of type Integer so that the comparison below works exactly as before.
			Integer client1 = lst1.get(id1);
			Integer client2 = lst2.get(id2);
			// BUG (not fixed on purpose, refactoring must not change behaviour): == on two Integer
			// objects compares references, not values. Java only caches Integer values from -128 to
			// 127, so for client IDs of 128 or more two equal IDs are different objects: none of the
			// three branches matches, id1/id2 never move and the loop never ends.
			if (client1 == client2) {
				joined.add(client1);
				id1++;
				id2++;
			} else if (client1 < client2) {
				id1++;
			} else if (client1 > client2) {
				id2++;
			}
		}
		return joined;
	}

	public String printItemset(Set<Integer> itemset) {
		String output = "{";
		for (int item : itemset) {
			output += m_catalog.getItemByID(item).name();
			// BUG (not fixed on purpose, refactoring must not change behaviour): the separator is also
			// added after the last item, so the result looks like "{a, b, }".
			output += ", ";
		}
		return output + "}";
	}
}
