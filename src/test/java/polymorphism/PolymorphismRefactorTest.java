package polymorphism;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PolymorphismRefactorTest {

  @Nested
  class AnimalTest {

    @Test
    void nameField_shouldBePrivateString() throws Exception {
      Field name = Animal.class.getDeclaredField("name");

      assertTrue(Modifier.isPrivate(name.getModifiers()));
      assertEquals(String.class, name.getType());
    }

    @Test
    void speak_shouldBeOverridableInstanceMethodReturningString() throws Exception {
      Method speak = Animal.class.getDeclaredMethod("speak");

      assertEquals(String.class, speak.getReturnType());
      assertFalse(Modifier.isStatic(speak.getModifiers()));
      assertFalse(Modifier.isFinal(speak.getModifiers()));
    }

    @Test
    void getDetails_shouldUsePolymorphismCallingSpeak() {
      class Parrot extends Animal {
        public Parrot(String name) { super(name); }
        @Override public String speak() { return "Squawk"; }
      }

      Animal animal = new Parrot("Poly");
      String details = animal.getDetails();

      assertTrue(details.contains("Poly"));
      assertTrue(details.contains("Parrot"));
      assertTrue(details.contains("Squawk"));
    }
  }

  @Nested
  class DogTest {

    @Test
    void shouldExtendAnimal() {
      assertEquals(Animal.class, Dog.class.getSuperclass());
    }

    @Test
    void shouldNotRedeclareCommonField_name() {
      assertThrows(NoSuchFieldException.class, () -> Dog.class.getDeclaredField("name"));
    }

    @Test
    void breedField_shouldExistAndBePrivate() throws Exception {
      Field breed = Dog.class.getDeclaredField("breed");

      assertTrue(Modifier.isPrivate(breed.getModifiers()));
      assertEquals(String.class, breed.getType());
    }

    @Test
    void speak_shouldReturnWoof_andWorkThroughAnimalReference() {
      Dog dog = new Dog("Rex", "Bulldog");
      Animal animal = dog;

      assertEquals("Woof", dog.speak());
      assertEquals("Woof", animal.speak());
    }

    @Test
    void getDetails_shouldContainTypeNameAndSpeak() {
      Dog dog = new Dog("Buddy", "Beagle");

      String details = dog.getDetails();

      assertTrue(details.contains("Buddy"));
      assertTrue(details.contains("Dog"));
      assertTrue(details.contains("Woof"));
    }
  }

  @Nested
  class CatTest {

    @Test
    void shouldExtendAnimal() {
      assertEquals(Animal.class, Cat.class.getSuperclass());
    }

    @Test
    void shouldNotRedeclareCommonField_name() {
      assertThrows(NoSuchFieldException.class, () -> Cat.class.getDeclaredField("name"));
    }

    @Test
    void livesField_shouldExistAndBePrivate() throws Exception {
      Field lives = Cat.class.getDeclaredField("lives");

      assertTrue(Modifier.isPrivate(lives.getModifiers()));
      assertEquals(int.class, lives.getType());
    }

    @Test
    void speak_shouldReturnMeow_andWorkThroughAnimalReference() {
      Cat cat = new Cat("Misty", 9);
      Animal animal = cat;

      assertEquals("Meow", cat.speak());
      assertEquals("Meow", animal.speak());
    }

    @Test
    void getDetails_shouldContainTypeNameAndSpeak() {
      Cat cat = new Cat("Luna", 7);

      String details = cat.getDetails();

      assertTrue(details.contains("Luna"));
      assertTrue(details.contains("Cat"));
      assertTrue(details.contains("Meow"));
    }
  }

  @Test
  void polymorphism_shouldWorkInCollectionsAndHelperMethods() {
    Animal[] animals = new Animal[] {
        new Dog("Rex", "Bulldog"),
        new Cat("Misty", 9)
    };

    String sounds = Arrays.stream(animals)
        .map(Animal::speak)
        .reduce("", (a, b) -> a + (a.isEmpty() ? "" : ",") + b);

    assertEquals("Woof,Meow", sounds);
    assertEquals("Woof", saySomething(new Dog("Buddy", "Beagle")));
    assertEquals("Meow", saySomething(new Cat("Luna", 8)));
  }

  private String saySomething(Animal animal) {
    return animal.speak();
  }
}
