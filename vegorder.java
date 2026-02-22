package zomato;

public class vegorder implements Order {
	 String order;
vegorder(String order){
	this.order=order;

}
public  void getorder() {
	System.out.println(order);
}
}
