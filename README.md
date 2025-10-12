# Java OOP Kata

A teaching kata to practice the four pillars of Object-Oriented Programming (OOP) in Java:
- Encapsulation
- Inheritance
- Abstraction
- Polymorphism

This repository is designed for training purposes. The unit tests define the expected outcomes, and some code under `src/main` is intentionally (slightly) incorrect/incomplete to guide learners through refactoring. The goal is to make all tests pass by applying the appropriate OOP concepts.

## Prerequisites
- Java 21+
- Maven 4.0+

Check your versions:
- `java -version`
- `mvn -v`

## Quick start
1. Clone the repo
   - `git clone <url>`
   - `cd java-poo-kata`
2. Run the tests
   - `mvn -q -DskipTests` (optional, to verify main sources compile)
   - `mvn test` (runs all tests)

If some tests fail, that’s expected: they express the requirements you must implement in `src/main/java`.

## Project structure
```
src/
  main/java/
    encapsulation/BankAccount.java
    inheritance/Employee.java, Manager.java, Intern.java
    abstraction/Shape.java, Circle.java, Rectangle.java
    polymorphism/Animal.java, Dog.java, Cat.java
  test/java/
    encapsulation/EncapsulationRefactorTest.java
    inheritance/InheritanceRefactorTest.java
    abstraction/AbstractionRefactorTest.java
    polymorphism/PolymorphismRefactorTest.java
```

## Exercises and expectations

Each test package precisely describes the expectations via assertions and reflection (field visibility, inheritance, abstract methods, overrides, etc.). Summary below:

### 1) Encapsulation
- Key file: `encapsulation/BankAccount.java`
- Typical expectations (see tests):
  - Private fields, accessed via getters/setters/business methods.
  - Invariants enforced (e.g., no negative balance depending on the exercise rule).
  - Public methods guard the internal state.

### 2) Inheritance
- Key files: `inheritance/Employee.java`, `Manager.java`, `Intern.java`
- Expectations (see tests):
  - `Manager` and `Intern` must extend `Employee`.
  - Do not redeclare common fields (`name`, `baseSalary`) in subclasses.
  - Keep specific fields private (e.g., `bonus`, `monthsInterned`).
  - Correctly override `calculateSalary()` and use polymorphism inside `getDetails()`.

### 3) Abstraction
- Key files: `abstraction/Shape.java`, `Circle.java`, `Rectangle.java`
- Expectations (see tests):
  - `Shape` must be an abstract class with an abstract method `area()`.
  - Common field `name` is private in `Shape` (do not redeclare it in subclasses).
  - `Circle` and `Rectangle` extend `Shape`, keep their specific fields private, and compute `area()` correctly.
  - `getDetails()` should rely on polymorphism (calls `area()` dynamically).

### 4) Polymorphism
- Key files: `polymorphism/Animal.java`, `Dog.java`, `Cat.java`
- Expectations (see `PolymorphismRefactorTest`):
  - `Animal` has a private `name` field and an overridable instance method `speak()` returning `String`.
  - `getDetails()` uses polymorphism (calls `speak()`).
  - `Dog` and `Cat` extend `Animal`, must not redeclare `name`, keep their specific fields private, and override `speak()` ("Woof" / "Meow").
  - Polymorphism should work via upcasting, collections, and helper methods that accept an `Animal`.

## Tips for success
- Read the tests: they are the most precise specification of the expected behavior.
- Move in small steps: turn a failing test green, commit, then move to the next.
- Respect the required visibility (private/protected/public).
- Avoid duplicating fields already present in a superclass.
- Use the `@Override` annotation when overriding to prevent mistakes.
- Keep `getDetails()` simple and based on instance method calls (polymorphism).

## Useful commands
- Run all tests: `mvn test`
- Run a targeted test (example):
  - `mvn -Dtest=inheritance.InheritanceRefactorTest test`
- Clean then rebuild: `mvn clean test`

## Learning outcomes
- Understand and apply: encapsulation, inheritance, abstraction, polymorphism.
- Use unit tests as a safety net and living documentation.
- Produce a simple, idiomatic, and readable design.

## License
This project is licensed under the MIT License. See the LICENSE file at the repository root for details.

---
Last updated: 2025-10-12
