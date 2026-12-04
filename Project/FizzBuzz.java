public class FizzBuzz {

    public static boolean isFizzBuzz(int n) {
        return n % 3 == 0 && n % 5 == 0;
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
}
