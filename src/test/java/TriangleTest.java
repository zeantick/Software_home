import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TriangleTest {

    @Test
    void testEquilateral() {
        assertEquals("Equilateral", Triangle.triangleType(50, 50, 50));
    }

    @Test
    void testIsosceles() {
        assertEquals("Isosceles", Triangle.triangleType(50, 50, 30));
        assertEquals("Isosceles", Triangle.triangleType(50, 30, 50));
        assertEquals("Isosceles", Triangle.triangleType(30, 50, 50));
    }

    @Test
    void testScalene() {
        assertEquals("Scalene", Triangle.triangleType(30, 40, 50));
    }

    @Test
    void testNotATriangle() {
        assertEquals("NotATriangle", Triangle.triangleType(1, 2, 3));
    }

    @Test
    void testOutOfRangeLow() {
        assertEquals("Value of a is not in range", Triangle.triangleType(0, 50, 50));
    }

    @Test
    void testOutOfRangeHigh() {
        assertEquals("Value of b is not in range", Triangle.triangleType(50, 101, 50));
    }
}