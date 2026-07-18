package improveCodeWithDip;

public class Employee {
	
	Database database;

    public Employee(Database database) {

    	this.database=database;
    
    }

    public void saveEmployee(String employeeData) {
 
    	database.save(employeeData);
    
    }

}
