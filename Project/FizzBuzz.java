public class FizzBuzz {

    public static String convert(int number) {
        if (isFizzBuzz(number)) {
            return "FizzBuzz";
        }
        if (number % 3 == 0) {
            return "Fizz";
        }
        if (isBuzz(number)) {
            return "Buzz";
        }
        return String.valueOf(number);
    }

    public static boolean isFizzBuzz(int n) {
        return n % 15 == 0;
    }

    public static boolean isBuzz(int n) {
        return n % 5 == 0;
    }

    public static int countFrom1To100() {
        int count = 0;
        for (int i = 1; i <= 100; i++) {
            if (isFizzBuzz(i)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }
}