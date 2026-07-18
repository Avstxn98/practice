package dipChallenge;

public class Order {
    
	CreditCardPayment creditCardPayment;
	
    public Order() {
    	
    	 creditCardPayment = new CreditCardPayment();
    }
    
    public void placeOrder() {
    	
    	creditCardPayment.processPayment(); 
    }
}

