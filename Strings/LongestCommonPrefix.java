// LeetCode 14 - Longest Common Prefix
// Approach: Start with the first string as prefix; shorten until each string starts with it.
// TC: O(N * M^2) worst case for repeated indexOf/substring operations | SC: O(M).
// N = number of strings; M = maximum string length.

class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) return "";
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }
}
