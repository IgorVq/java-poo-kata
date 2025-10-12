package abstraction;

public class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public double area() {
        return 0.0;
    }

    public String getDetails() {
        return name + " (" + this.getClass().getSimpleName() + ") - Area: " + area();
    }
}
