package abstraction;

public class Rectangle {
    private String name;
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        this.name = name;
        this.width = width;
        this.height = height;
    }

    public double area() {
        return 0.0; // incorrect on purpose for the exercise (should be width * height)
    }

    public String getDetails() {
        return name + " (Rectangle) - Area: " + area();
    }
}
