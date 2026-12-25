
package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    void marksBelowPassBoundary() {
        assertEquals("FAIL", App.calculateGrade(40));
    }

    @Test
    void marksAtPassBoundary() {
        assertEquals("PASS", App.calculateGrade(41));
    }

    @Test
    void marksBelowAGradeBoundary() {
        assertEquals("PASS", App.calculateGrade(84));
    }

    @Test
    void marksAtAGradeBoundary() {
        assertEquals("A", App.calculateGrade(85));
    }

    @Test
    void zeroMarks() {
        assertEquals("FAIL", App.calculateGrade(0));
    }

    @Test
    void fullMarks() {
        assertEquals("A", App.calculateGrade(100));
    }

    @Test
    void negativeMarksAreInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> App.calculateGrade(-5));
    }

    @Test
    void marksAbove100AreInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> App.calculateGrade(101));
    }
}
