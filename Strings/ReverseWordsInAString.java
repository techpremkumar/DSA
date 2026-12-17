// LeetCode 151 - Reverse Words in a String
// Approach: Extract words and insert each at the beginning of the result.
// TC: O(n^2) worst case due to insert(0, ...) | SC: O(n).

class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();
        int n = s.length(), i = 0;
        while (i < n) {
            while (i < n && s.charAt(i) == ' ') i++;
            if (i >= n) break;
            int j = i + 1;
            while (j < n && s.charAt(j) != ' ') j++;
            String sub = s.substring(i, j);
            if (result.length() == 0) result.append(sub);
            else result.insert(0, sub + " ");
            i = j;
        }
        return result.toString();
    }
}
