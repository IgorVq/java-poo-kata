package inheritance;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Inheritance - Employee refactoring tests")
class InheritanceRefactorTest {

  @Nested
  class EmployeeTest {

    @Test
    @DisplayName("Employee.calculateSalary() should return the base salary")
    void calculateSalary_shouldReturnBaseSalary() {
      Employee employee = new Employee("Alice", 1200.0);

      assertEquals(1200.0, employee.calculateSalary(), 0.001);
    }

    @Test
    @DisplayName("Employee.getDetails() should contain the name, role, and salary")
    void getDetails_shouldContainNameRoleAndSalary() {
      Employee employee = new Employee("Bob", 1000.0);

      String details = employee.getDetails();

      assertTrue(details.contains("Bob"));
      assertTrue(details.contains("Employee"));
      assertTrue(details.contains("1000.0"));
    }

    @Test
    void commonFieldsShouldBePrivate() throws Exception {
      Field name = Employee.class.getDeclaredField("name");
      Field baseSalary = Employee.class.getDeclaredField("baseSalary");

      assertTrue(Modifier.isPrivate(name.getModifiers()));
      assertTrue(Modifier.isPrivate(baseSalary.getModifiers()));
    }
  }
  
  @Nested
  class ManagerTest {

    @Test
    void shouldExtendEmployee() {
      assertEquals(Employee.class, Manager.class.getSuperclass());
    }

    @Test
    void shouldNotRedeclareCommonFields() {
      assertThrows(NoSuchFieldException.class, () -> Manager.class.getDeclaredField("name"));
      assertThrows(NoSuchFieldException.class, () -> Manager.class.getDeclaredField("baseSalary"));
    }

    @Test
    void bonusFieldShouldExistAndBePrivate() throws Exception {
      Field bonus = Manager.class.getDeclaredField("bonus");
      assertTrue(Modifier.isPrivate(bonus.getModifiers()));
      assertEquals(double.class, bonus.getType());
    }

    @Test
    void calculateSalary_polymorphismShouldUseOverride() {
      Manager manager = new Manager("Charlie", 1500.0, 300.0);

      assertEquals(1800.0, manager.calculateSalary(), 0.001);
    }

    @Test
    void getDetails_shouldMentionManagerAndCorrectSalary() {
      Manager manager = new Manager("Diane", 2000.0, 500.0);

      String details = manager.getDetails();

      assertTrue(details.contains("Diane"));
      assertTrue(details.contains("Manager"));
      assertTrue(details.contains("2500.0"));
    }
  }
  
  @Nested
  class InternTest {

    @Test
    void shouldExtendEmployee() {
      assertEquals(Employee.class, Intern.class.getSuperclass());
    }

    @Test
    void shouldNotRedeclareCommonFields() {
      assertThrows(NoSuchFieldException.class, () -> Intern.class.getDeclaredField("name"));
      assertThrows(NoSuchFieldException.class, () -> Intern.class.getDeclaredField("baseSalary"));
    }

    @Test
    void monthsInternedFieldShouldExistAndBePrivate() throws Exception {
      Field months = Intern.class.getDeclaredField("monthsInterned");
      assertTrue(Modifier.isPrivate(months.getModifiers()));
      assertEquals(int.class, months.getType());
    }

    @Test
    void calculateSalary_polymorphismShouldUseOverride() {
      Intern intern = new Intern("Eve", 1000.0, 6);

      assertEquals(500.0, intern.calculateSalary(), 0.001);
    }

    @Test
    void getDetails_shouldMentionInternAndCorrectSalary() {
      Intern intern = new Intern("Frank", 800.0, 3);

      String details = intern.getDetails();

      assertTrue(details.contains("Frank"));
      assertTrue(details.contains("Intern"));
      assertTrue(details.contains("400.0"));
    }
  }

}
