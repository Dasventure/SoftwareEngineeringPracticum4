package Core;

// Refactoring: Rename Method (applied to the enum) - https://refactoring.guru/rename-method
// Renamed from Order_Status to OrderStatus: Java type names use CamelCase without underscores.
public enum OrderStatus {
	STARTED, PAYED, DELIVERED, CANCELED;
}
