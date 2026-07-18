package dipSolution;

public class Order {
    
	Payment payment;
	
    public Order(Payment payment) {
    	
    	this.payment=payment;
    }
    
    public void placeOrder() {
    	
        payment.processPayment(); 
    }
}

