package abstraction;

public class Circle {
    private String name;
    private double radius;

    public Circle(String name, double radius) {
        this.name = name;
        this.radius = radius;
    }

    public double area() {
        return 0.0; // incorrect on purpose for the exercise (should be Math.PI * r^2)
    }

    public String getDetails() {
        return name + " (Circle) - Area: " + area();
    }
}
