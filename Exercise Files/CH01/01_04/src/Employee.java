package srpChallenge;

public class Employee {

	public double calculateBonus(String type, double salary) {

		if (type.equals("Manager")) {
			return calcDevBonus(salary); // Logic to calculate bonus of Managers
		} else if (type.equals("Developer")) {
			return calcDevBonus(salary); // Logic to calculate bonus of Developer
		} else if (type.equals("Intern")) {
			return calcInternBonus(salary); // Logic to calculate bonus of Intern
		} else {
			return 0; // No bonus for other types
		}
		// You can add new employee type here

	}

	private double calcManagerBonus(double salary) {
		return salary * 0.2;

	}

	private double calcDevBonus(double salary) {
		return salary * 0.1;

	}

	private double calcInternBonus(double salary) {
		return salary * 0.05;

	}

}
