package Core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Category {

	// Refactoring: Replace Magic Number with Symbolic Constant
	// https://refactoring.guru/replace-magic-number-with-symbolic-constant
	// The hard-coded list of default categories inside the constructor is now a named constant.
	private static final String[] BASIC_CATEGORIES = {"Phone", "Tablet", "Computer", "Image", "Sound",
			"Home & Living", "Kitchen", "Travel", "Fashion", "Sport"};

	private ArrayList<String> m_categories;

	public Category() {
		// Refactoring: Substitute Algorithm - https://refactoring.guru/substitute-algorithm
		// The manual loop that copied the array element by element is replaced by Arrays.asList().
		m_categories = new ArrayList<String>(Arrays.asList(BASIC_CATEGORIES));
	}

	// Refactoring: Encapsulate Collection - https://refactoring.guru/encapsulate-collection
	// The internal list was returned directly, so callers could add duplicates and bypass
	// addCategory(). A read-only view is returned instead.
	public List<String> getCategories() {
		return Collections.unmodifiableList(m_categories);
	}

	public void addCategory(String category) {
		if (!m_categories.contains(category))
			m_categories.add(category);
	}
}
