package com.fos;
import java.util.Scanner;
public class Test {

	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		FoodOrderingService service = new FoodOrderingService();
		while (true) {
			System.out.println("***********************************");
			System.out.println("***********************************");
			System.out.println("**Welcome to Food Ordering System**");
			System.out.println("***********************************");
			System.out.println("******1. Create Customer***********");
			System.out.println("******2. Create Order**************");
			System.out.println("******3. Add Amount****************");
			System.out.println("******4. Cancel Order**************");
			System.out.println("******5. View Orders***************");
			System.out.println("******6. Delete Order**************");
			System.out.println("******7. Exit**********************");
			System.out.println("***********************************");
			System.out.println("Enter your choice:");
			int choice = obj.nextInt();
			switch(choice) {
			case 1 : {
				System.out.println("Enter customer id:");
				int cus_id = obj.nextInt();
				System.out.println("Enter customer name:");
				String cus_name = obj.next();
				service.createCustomer(cus_id,  cus_name);
				break;
			}
			case 2: {
				System.out.println("Enter customer id:");
				int cus_id = obj.nextInt();
				System.out.println("Enter Order Type (Delivery/Pickup):");
				String order_type = obj.next();
				System.out.println("Enter Order Number:");
				String order_number = obj.next();
				System.out.println("Enter Initial Order Amount:");
				double amount = obj.nextDouble();
				service.createOrder(cus_id, order_type, order_number, amount);
				break;
			}
			case 3: {
				System.out.println("Enter Order Number:");
				String order_number = obj.next();
				System.out.println("Enter Amount:");
				double amount = obj.nextDouble();
				service.addAmount(order_number, amount);
				break;
			}
			case 4: {
				System.out.println("Enter Order Number:");
				String order_number = obj.next();
				service.cancelOrder(order_number);
				break;
			}
			case 5: {
				service.viewOrders();
				break;
			}
			case 6: {
				System.out.println("Enter Order Number:");
				String order_number = obj.next();
				service.deleteOrder(order_number);
				break;
			}
			case 7: {
				System.out.println("Thank you for using Food Ordering System");
				obj.close();
				return;
			}
			default:
				System.out.println("Please enter a valid choice");
			}
		}
		
		// TODO Auto-generated method stub

	}

}
