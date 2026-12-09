/**
 * Exercise (Chapter 1: Introduction to Java) — while loops and integer
 * arithmetic.
 *
 * Complete {@link #digitSum(int)} below using a while loop.
 *
 * Relevant reading: 1.8.3. while Loops (and 1.2. Variables and Types).
 */
public class DigitSum {

    public static void main(String[] args) {
        // Should print 15 (1 + 2 + 3 + 4 + 5) once digitSum is implemented.
        System.out.println("digitSum(12345) = " + digitSum(12345));
    }

    /**
     * Returns the sum of the decimal digits of {@code n}. Negative numbers are
     * treated by their absolute value, so {@code digitSum(-123) == 6}.
     *
     * @param n any int
     * @return the sum of its decimal digits
     */
    public static int digitSum(int n) {
        // TODO: complete
        n = Math.abs(n);
        int digit_count = -1;
        int pow_of_10 = -1;
        for (int i = 0; pow_of_10 <= n; i++) {
            pow_of_10 = (int) Math.pow(10, i);
            digit_count += 1;
        }
        int[] digits = new int[digit_count];
        for (int i = 0; i < digit_count; i++) {
            pow_of_10 = (int) Math.pow(10, digit_count - 1 - i);
            int digit = (int) n / pow_of_10;
            n -= digit * pow_of_10;
            digits[i] = digit;
        }
        int sum = 0;
        for (int i : digits) {
            sum += i;
        }
        return sum;
    }
}
