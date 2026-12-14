package inheritance;

import lombok.Getter;

@Getter
public class Manager extends Employee {
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }

    @Override
    public String getDetails() {
        return getName() + " (Manager) - Salary: " + calculateSalary();
    }
}
