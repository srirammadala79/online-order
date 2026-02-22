package zomato;

public class nonvegorder implements Order {
String order;
nonvegorder(String order){
	this.order=order;
	
}
public void getorder() {
	System.out.println(order);
}
}
