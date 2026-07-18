package improveCodeWithIsp;

public class Manager implements Employee,Bonus {
	
	public double calculateSalary() {
        return 20000;
    }

    public int calculateBonus() {
        return 1000;  
    }


}
