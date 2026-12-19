// LeetCode 409 - Longest Palindrome
// Approach: Use the largest even part of each frequency; use one odd character as center.
// TC: O(n) | SC: O(n) for toCharArray(); fixed 128-entry frequency array is O(1).
// Assumes ASCII input (character values below 128).

class Solution {
    public int longestPalindrome(String s) {
        int[] hash = new int[128];
        for (char c : s.toCharArray()) {
            hash[c]++;
        }
        boolean flag = false;
        int res = 0;
        for (int count : hash) {
            res += (count / 2) * 2;
            if (count % 2 != 0) flag = true;
        }
        return flag ? res + 1 : res;
    }
}
