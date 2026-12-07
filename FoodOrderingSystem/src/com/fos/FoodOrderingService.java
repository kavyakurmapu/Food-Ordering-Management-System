package com.fos;
import java.util.LinkedHashMap;
public class FoodOrderingService {
	LinkedHashMap<Integer, Customer> customers;
	LinkedHashMap<String, Order> orders;
	public FoodOrderingService() {
		customers = new LinkedHashMap<>();
		orders = new LinkedHashMap<>();
	}
	public void createCustomer(int cus_id, String cus_name) {
		if(customers.containsKey(cus_id)) {
			System.out.println("Customer id already exist");
		}else {
			Customer cus = new Customer(cus_id, cus_name);
			customers.put(cus_id, cus);
			System.out.println("Customer created successfully");
		}
	}
	public void createOrder(int cus_id, String order_type, String order_number, double amount) {
		if(customers.containsKey(cus_id)) {
			if(orders.containsKey(order_number)) {
				System.out.println("Order number already exist");
			}else {
				Customer obj = customers.get(cus_id);
				if(order_type.equalsIgnoreCase("Delivery")){
					Order order = new DeliveryOrder(order_number, obj, amount);
					orders.put(order_number,  order);
					System.out.println("Delivery order created successfully");
				}else if(order_type.equalsIgnoreCase("Pickup")) {
					Order order = new PickupOrder(order_number, obj, amount);
					orders.put(order_number, order);
					System.out.println("Pickup order created successfully");
				}else {
					System.out.println("Invalid order type");
				}
			}
			}else {
				System.out.println("Customer id not exist");
		}
	}
	public void addAmount(String order_number, double amount) {
		if(orders.containsKey(order_number)) {
			Order order = orders.get(order_number);
			order.addAmount(amount);
		}else {
			System.out.println("Invalid order number");
		}
	}
	public void cancelOrder(String order_number) {
		if(orders.containsKey(order_number)) {
		Order order = orders.get(order_number);
		order.cancelOrder();
	}else {
		System.out.println("Invalid order number");
	}
}
public void deleteOrder(String order_number) {
	if(orders.containsKey(order_number)) {
		orders.remove(order_number);
		System.out.println("Order deleted successfully");
		}else {
			System.out.println("Invalid order number");
	}
}
public void viewOrders() {
	for (Order order : orders.values()) {
		System.out.println(order);
	}
	// TODO Auto-generated method stub
	
}

	
	

}
