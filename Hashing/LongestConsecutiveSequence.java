import java.util.*;

public class LongestConsecutiveSequence {
    // LeetCode 128: find the length of the longest consecutive sequence.
    public int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();

        for (int num : nums) {
            values.add(num);
        }

        int longest = 0;

        for (int num : values) {
            // Start only when the previous number is absent.
            if (!values.contains(num - 1)) {
                int current = num;
                int count = 1;

                while (values.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    // Average TC: O(n), SC: O(n).
}
