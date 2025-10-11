package inheritance;

import lombok.Getter;

@Getter
public class Intern {
    private String name;
    private double baseSalary;
    private int monthsInterned;

    public Intern(String name, double baseSalary, int monthsInterned) {
        this.name = name;
        this.baseSalary = baseSalary;
        this.monthsInterned = monthsInterned;
    }

    public double calculateSalary() {
        return baseSalary * 0.5;
    }

    public String getDetails() {
        return name + " (Intern) - Salary: " + calculateSalary() + ", Months: " + monthsInterned;
    }
}
