package inheritance;

import lombok.Getter;

@Getter
public class Employee {
    private String name;
    private double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public String getDetails() {
        return name + " (Employee) - Salary: " + calculateSalary();
    }
}
