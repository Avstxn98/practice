package srpSolution;

public class Employee {
	
    public double calculateBonus(String type, double salary) {
              
    	if (type.equals("Manager")) {
    
        	return calculateManagerBonus(); // Method to calculate bonus of Manager
            
        } else if (type.equals("Developer")) {
 
        	return calculateDeveloperBonus(); // Method to calculate bonus of Developer
        
        } else {
        	return 0;
        }
    	// Add new Employee Type here -- 1 Responsibility
    }
    
    // Bonus calculation methods
    private double calculateManagerBonus() {
        return 5000; // Logic for manager bonus -- 1 Responsibility
    }
    
    
    private double calculateDeveloperBonus() {
        return 3000; // Logic for developer bonus -- 1 Responsibility
    }
}

