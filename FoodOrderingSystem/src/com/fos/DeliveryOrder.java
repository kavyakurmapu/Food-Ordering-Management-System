package com.fos;

public class DeliveryOrder extends Order{
	private static final double DELIVERY_CHARGE = 40;
	public DeliveryOrder(String orderNumber, Customer customer, double totalAmount) {
		super(orderNumber, customer, totalAmount + DELIVERY_CHARGE);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void cancelOrder() {
		if(getTotalAmount() > 0) {
			setTotalAmount(0);
			System.out.println("Order cancelled successfully");
			System.out.println("Order Amount: " + getTotalAmount());
		}else {
			System.out.println("Order is already cancelled");
		}	
	}	
	}