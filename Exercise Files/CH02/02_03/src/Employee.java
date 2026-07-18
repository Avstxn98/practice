package ocpChallenge;

public class Employee {

	private String type;

    public Employee(String type) {
        this.type = type;
    }
	
    // This method violates the open close principle
    public double calculateBonus() {
        if (type.equals("Manager")) {
            return calculateManagerBonus();
   
        } else if (type.equals("RegularEmployee")) {
            return calculateEmployeeBonus();
        }
        return 0;
    }
    
    
    private double calculateManagerBonus() {
        return 5000; // Example bonus for a manager
    }

    private double calculateEmployeeBonus() {
        return 2000; // Example bonus for a regular employee
    }
    
    
    
}
