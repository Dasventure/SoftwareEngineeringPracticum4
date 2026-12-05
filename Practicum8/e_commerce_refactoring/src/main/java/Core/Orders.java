package Core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Orders {
	private List<Order> m_orders;
	private HashMap<Integer, Order> m_id_order;

	/**
	 * Create empty order history
	 */
	public Orders() {
		m_orders = new ArrayList<Order>();
		m_id_order = new HashMap<Integer, Order>();
	}


	public void addOrder(Order order) {
		m_orders.add(order);
		m_id_order.put(order.ID(), order);
	}

	public List<Order> getAllOrders() {
		return m_orders;
	}

	public Order getOrder(int oid) {
		return m_id_order.get(oid);
	}

	public OrderStatus getOrderStatus(int oid) {
		return m_id_order.get(oid).getStatus();
	}

	public boolean requestOrderCancel(int oid) {
		// Refactoring: Substitute Algorithm - https://refactoring.guru/substitute-algorithm
		// The linear search through m_orders is replaced by a lookup in m_id_order, which already
		// maps every order ID to its order. Order IDs are unique, so the result is the same.
		Order order = m_id_order.get(oid);
		return order != null && order.requestCancel();
	}
}
