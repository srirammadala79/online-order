package zomato;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Customer o = null;
		Order or = null;
		while (true) {	
			System.out.println("1. Register Prime Customer\r\n" + "2. Register Normal Customer\r\n"
					+ "3. Place Veg Order\r\n" + "4. Place Non-Veg Order\r\n" + "5. View Order History\r\n"
					+ "6. Process Payment\r\n" + "7. Exit\r\n" + "Choose a");
			Scanner sc = new Scanner(System.in);
			int num = sc.nextInt();
			sc.nextLine();
			switch (num) {
			case 1: 
				o = new PrimeCustomer();
				o.gis();
				break;
			
			case 2: 
				o = new normalcustomer();
				o.gis();
				break;
			
			case 3: 
				System.out.println("enter");
				String ord = sc.nextLine();
				or = new vegorder(ord);
				if (o.getname() == "pc") {
					PrimeCustomer ps1 = (PrimeCustomer) o;
					ps1.addorder(or);
				} else {
					normalcustomer nc1 = (normalcustomer) o;
					nc1.addorder(or);
				}
				break;
			
			case 4: 
				System.out.println("enter");
				String ord1 = sc.nextLine();
				or = new nonvegorder(ord1);
				if (o.getname() == "pc") {
					PrimeCustomer ps1 = (PrimeCustomer) o;
					ps1.addorder(or);
				} else {
					normalcustomer nc1 = (normalcustomer) o;
					nc1.addorder(or);
				}
				break;
			
			case 5: 
				if (o.getname() == "pc") {
					PrimeCustomer ps1 = (PrimeCustomer) o;
					ps1.history();
				} else {
					normalcustomer nc1 = (normalcustomer) o;
					nc1.history();
				}
				break;
			
			case 6: 
				if (o.getname() == "pc") {
					PrimeCustomer ps1 = (PrimeCustomer) o;
					ps1.payment();
				} else {
					normalcustomer nc1 = (normalcustomer) o;
					nc1.payment();
				}
				break;
	
			case 7: 
				return;
			
			}
		}
	}

}
