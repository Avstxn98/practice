package dipSolution;

public class Main {
	
	 public static void main(String[] args) {
	       
		 
		// CreditCardPayment creditCardPayment=new CreditCardPayment();
		 
		 OnlinePayment onlinePayment=new OnlinePayment();
		 
		 
		 Order order =new Order(onlinePayment);
		 
		 order.placeOrder();
	 
	 }

}
