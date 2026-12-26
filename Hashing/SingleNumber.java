public class SingleNumber {
    // LeetCode 136: every value appears twice except one.
    public int singleNumber(int[] nums) {
        int answer = 0;

        for (int num : nums) {
            answer ^= num;
        }

        return answer;
    }

    // TC: O(n), SC: O(1).
    // XOR properties: x ^ x = 0 and x ^ 0 = x.
}
