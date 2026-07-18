package improveCodeWithDip;

public class Main {
	
	 public static void main(String[] args) {
	     
		// AwsDatabase awsDatabase=new AwsDatabase();
		 
		 
		 AzureDatabase azureDatabase=new AzureDatabase();
		 
		 Employee emp = new Employee(azureDatabase);
	     
		 emp.saveEmployee("Employee 1");
	    
	 
	 }

}
