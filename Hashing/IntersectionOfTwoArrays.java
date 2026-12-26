import java.util.*;

public class IntersectionOfTwoArrays {
    // LeetCode 349: return unique values present in both arrays.
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> values = new HashSet<>();
        Set<Integer> result = new HashSet<>();

        for (int num : nums1) {
            values.add(num);
        }

        for (int num : nums2) {
            if (values.contains(num)) {
                result.add(num);
            }
        }

        int[] answer = new int[result.size()];
        int index = 0;

        for (int num : result) {
            answer[index++] = num;
        }

        return answer;
    }

    // Average TC: O(n + m), SC: O(n + m).
}
