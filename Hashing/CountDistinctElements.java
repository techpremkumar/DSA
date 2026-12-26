import java.util.*;

public class CountDistinctElements {
    // GFG: count the number of distinct values in the array.
    public static int countDistinct(int[] arr) {
        Set<Integer> values = new HashSet<>();

        for (int num : arr) {
            values.add(num);
        }

        return values.size();
    }

    // Average TC: O(n), SC: O(n).
}
