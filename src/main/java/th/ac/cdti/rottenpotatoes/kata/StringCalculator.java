package th.ac.cdti.rottenpotatoes.kata;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

    private StringCalculator() {}

    /** Returns 0 for the empty string. */
    public static int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        if (numbers.contains(",")) {
            String[] parts = numbers.split("[,\n]");
            List<Integer> negatives = new ArrayList<>();
            int sum = 0;
            for (String part : parts) {
                int n = Integer.parseInt(part);
                if (n < 0) {
                    negatives.add(n);
                }
                sum = sum + n;
            }
            if (!negatives.isEmpty()) {
                throw new IllegalArgumentException("negatives not allowed: "
                        + negatives.stream().map(String::valueOf).collect(Collectors.joining(", ")));
            }
            return sum;
        }
        return Integer.parseInt(numbers);
    }
}