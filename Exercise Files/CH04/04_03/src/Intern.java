package ispChallenge;

public class Intern implements Employee {

	public double calculateSalary() {
        return 20000;
    }

	// This method violates ISP
    public int allocateStocks() {
        return 0;  // Interns do not receive stocks, so return 0
    }
}

