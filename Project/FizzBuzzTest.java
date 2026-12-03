import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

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
}