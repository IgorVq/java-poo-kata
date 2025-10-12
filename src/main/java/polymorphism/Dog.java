package polymorphism;

public class Dog extends Animal {
    private String name;
    private String breed;

    public Dog(String name, String breed) {
        super(name);
        this.name = name;
        this.breed = breed;
    }

    public String speak() {
        return "";
    }

    public String getDetails() {
        return name + " (Dog) says: " + speak();
    }
}
