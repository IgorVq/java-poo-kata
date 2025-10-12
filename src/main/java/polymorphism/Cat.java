package polymorphism;

public class Cat extends Animal {
    private String name;
    private int lives;

    public Cat(String name, int lives) {
        super(name);
        this.name = name;
        this.lives = lives;
    }

    public String speak() {
        return "";
    }

    public String getDetails() {
        return name + " (Cat) says: " + speak();
    }
}
