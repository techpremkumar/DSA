import java.util.*;

public class UnionOfTwoArrays {
    // GFG-style reusable method: return the sorted union without duplicates.
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        Set<Integer> values = new HashSet<>();

        for (int num : a) {
            values.add(num);
        }

        for (int num : b) {
            values.add(num);
        }

        ArrayList<Integer> answer = new ArrayList<>(values);
        Collections.sort(answer);
        return answer;
    }

    // Average TC: O((n + m) + k log k) including sorting,
    // where k is the number of distinct values. SC: O(n + m).
}
