package com.fos;

public abstract class Order {
	private String orderNumber;
	private Customer customer;
	private double totalAmount;
	public Order(String orderNumber, Customer customer, double totalAmount) {
		super();
		this.orderNumber = orderNumber;
		this.customer = customer;
		this.totalAmount = totalAmount;
	}
	public String getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	@Override
	public String toString() {
		return "Order [orderNumber=" +orderNumber + ",customer=" + customer+ ", totalAmount=" + totalAmount + "]";
	}
	public void addAmount(double amount) {
		totalAmount = totalAmount + amount;
		System.out.println("Total Amount: " + totalAmount);
	}
	public abstract void cancelOrder();

}
