package com.fos;

public class PickupOrder extends Order{
	private static final double MINIMUM_ORDER_AMOUNT = 500.00;
	public PickupOrder(String orderNumber, Customer customer, double totalAmount) {
		super(orderNumber, customer, totalAmount);
		// TODO Auto-generated constructor stub
	}
	public void removeAmount(double amount) {
		if (getTotalAmount() - amount >= MINIMUM_ORDER_AMOUNT) {
			setTotalAmount(getTotalAmount() - amount);
			System.out.println("Amount removed successfully");
			System.out.println("Remaining Order Amount is " + getTotalAmount());
		}else {
			System.out.println("Minimum Order Amount 500 is required");
		}
	}
	@Override
	public void cancelOrder() {
		setTotalAmount(0);
		System.out.println("Pickup Order cancelled successfully");
		}

}
