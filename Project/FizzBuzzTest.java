import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {

    @Test
    void multipleOf15IsFizzBuzz() {
        assertTrue(FizzBuzz.isFizzBuzz(15));
        assertTrue(FizzBuzz.isFizzBuzz(30));
        assertTrue(FizzBuzz.isFizzBuzz(90));
    }

    @Test
    void notMultipleOf15IsNotFizzBuzz() {
        assertFalse(FizzBuzz.isFizzBuzz(3));
        assertFalse(FizzBuzz.isFizzBuzz(5));
        assertFalse(FizzBuzz.isFizzBuzz(7));
    }

    @Test
    void countFizzBuzzFrom1To100() {
        assertEquals(6, FizzBuzz.countFrom1To100());
    }
}
