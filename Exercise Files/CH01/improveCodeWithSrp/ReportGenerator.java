package improveCodeWithSrp;


//ReportGenerator class handles only report generation
public class ReportGenerator {
	

	 // Method to generate report - Responsibility 1
	    public void generateReport(Employee e) {
	        System.out.println("Employee Report for: " + e.name);
	        System.out.println("Type: " + e.type);
	        System.out.println("Salary: " + e.salary);
	        // Additional logic to generate a pie chart, etc.
	    }
	    
	    
}
