package abstraction;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Abstraction - Shape refactoring tests")
class AbstractionRefactorTest {

  @Nested
  class ShapeTest {

    @Test
    @DisplayName("Shape class should be abstract")
    void classShouldBeAbstract() {
      assertTrue(Modifier.isAbstract(Shape.class.getModifiers()));
    }

    @Test
    @DisplayName("Shape.area() should be abstract and return a double")
    void areaShouldBeAbstractMethod() throws Exception {
      Method area = Shape.class.getDeclaredMethod("area");

      assertEquals(double.class, area.getReturnType());

      assertTrue(Modifier.isAbstract(area.getModifiers()));
    }

    @Test
    @DisplayName("Shape's common field 'name' should be private and of type String")
    void commonField_name_shouldBePrivate() throws Exception {
      Field name = Shape.class.getDeclaredField("name");

      assertTrue(Modifier.isPrivate(name.getModifiers()));

      assertEquals(String.class, name.getType());
    }

    @Test
    @DisplayName("getDetails() should use polymorphism and include the result of area()")
    void getDetails_shouldUsePolymorphismCallingArea() {
      class FakeShape extends Shape {
        public FakeShape(String name) { super(name); }
        @Override public double area() { return 42.0; }
      }

      Shape s = new FakeShape("PolyTest");
      String details = s.getDetails();

      assertTrue(details.contains("PolyTest"));
      assertTrue(details.contains("42.0"));
    }
  }

  @Nested
  class CircleTest {

    @Test
    @DisplayName("Circle should extend Shape")
    void shouldExtendShape() {
      assertEquals(Shape.class, Circle.class.getSuperclass());
    }

    @Test
    @DisplayName("Circle should not redeclare Shape's common field 'name'")
    void shouldNotRedeclareCommonFields() {
      assertThrows(NoSuchFieldException.class, () -> Circle.class.getDeclaredField("name"));
    }

    @Test
    @DisplayName("Field 'radius' should exist in Circle and be private (double)")
    void radiusFieldShouldExistAndBePrivate() throws Exception {
      Field radius = Circle.class.getDeclaredField("radius");

      assertTrue(Modifier.isPrivate(radius.getModifiers()));

      assertEquals(double.class, radius.getType());
    }

    @Test
    @DisplayName("Circle.area() should compute πr²")
    void area_shouldComputePiR2() {
      Circle circle = new Circle("C1", 2.0);

      assertEquals(Math.PI * 4.0, circle.area(), 0.0001);
    }

    @Test
    @DisplayName("Circle.getDetails() should mention 'Circle' and display the correct area")
    void getDetails_shouldMentionCircleAndCorrectArea() {
      Circle circle = new Circle("Round", 3.0);

      String details = circle.getDetails();

      assertTrue(details.contains("Round"));
      assertTrue(details.contains("Circle"));
      assertTrue(details.contains(String.valueOf(Math.PI * 9.0)));
    }
  }

  @Nested
  class RectangleTest {

    @Test
    @DisplayName("Rectangle should extend Shape")
    void shouldExtendShape() {
      assertEquals(Shape.class, Rectangle.class.getSuperclass());
    }

    @Test
    @DisplayName("Rectangle should not redeclare Shape's common field 'name'")
    void shouldNotRedeclareCommonFields() {
      assertThrows(NoSuchFieldException.class, () -> Rectangle.class.getDeclaredField("name"));
    }

    @Test
    @DisplayName("Fields 'width' and 'height' should exist in Rectangle and be private (double)")
    void widthAndHeightFieldsShouldExistAndBePrivate() throws Exception {
      Field width = Rectangle.class.getDeclaredField("width");
      Field height = Rectangle.class.getDeclaredField("height");

      assertTrue(Modifier.isPrivate(width.getModifiers()));
      assertTrue(Modifier.isPrivate(height.getModifiers()));
      assertEquals(double.class, width.getType());
      assertEquals(double.class, height.getType());
    }

    @Test
    @DisplayName("Rectangle.area() should compute width x height")
    void area_shouldComputeWidthTimesHeight() {
      Rectangle rectangle = new Rectangle("R1", 4.0, 5.0);

      assertEquals(20.0, rectangle.area(), 0.0001);
    }

    @Test
    @DisplayName("Rectangle.getDetails() should mention 'Rectangle' and display the correct area")
    void getDetails_shouldMentionRectangleAndCorrectArea() {
      Rectangle rectangle = new Rectangle("Box", 2.0, 6.0);

      String details = rectangle.getDetails();

      assertTrue(details.contains("Box"));
      assertTrue(details.contains("Rectangle"));
      assertTrue(details.contains("12.0"));
    }
  }
}
