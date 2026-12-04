import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzBuzzTest {

    @Test
    public void testNormalNumber() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("2", FizzBuzz.convert(2));
    }

    @Test
    public void testFizz() {
        assertEquals("Fizz", FizzBuzz.convert(3));
        assertEquals("Fizz", FizzBuzz.convert(6));
    }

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

    @Test
    void convertMultipleOf15ReturnsFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
        assertEquals("FizzBuzz", FizzBuzz.convert(30));
    }
        @Test
    public void testBuzz() {
        assertEquals("Buzz", FizzBuzz.convert(5));
        assertEquals("Buzz", FizzBuzz.convert(10));
        assertEquals("Buzz", FizzBuzz.convert(20));
    }
}    
