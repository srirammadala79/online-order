package zomato;

import java.util.ArrayList;

public class normalcustomer implements Customer {
ArrayList<Order> orderhi=new ArrayList<>(); 

public void addorder(Order o) {
orderhi.add(o);	
}
public void history() {
	System.out.println(orderhi);
}
public void gis() {
	System.out.println("primt customer ");
}
public String getname() {
	return "nc";
}
public void payment() {
	System.out.println("process payameen normal");
}
}
