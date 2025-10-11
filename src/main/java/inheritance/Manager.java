package inheritance;

import lombok.Getter;

@Getter
public class Manager {
    private String name;
    private double baseSalary;
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        this.name = name;
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    public double calculateSalary() {
        return baseSalary + bonus;
    }

    public String getDetails() {
        return name + " (Manager) - Salary: " + calculateSalary();
    }
}
