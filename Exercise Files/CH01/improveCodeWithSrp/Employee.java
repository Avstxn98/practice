package improveCodeWithSrp;

public class Employee {

    String name;
    String type; // Employee type (e.g., Manager, Developer)
    double salary;

    public Employee(String name, String type, double salary) {
        this.name = name;
        this.type = type;
        this.salary = salary;
    }

    // Method to manage employee data - Responsibility 1
    public void updateEmployeeData(String name, String type, double salary) {
        this.name = name;
        this.type = type;
        this.salary = salary;
    }

}

public interface Employee {

}