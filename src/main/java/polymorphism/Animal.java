package polymorphism;

public class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String speak() {
        return "Some sound";
    }

    public String getDetails() {
        return name + " (" + this.getClass().getSimpleName() + ") says: " + speak();
    }
}
