// LeetCode 917 - Reverse Only Letters
// Approach: Two pointers swap letters from both ends; punctuation stays in place.
// TC: O(n) | SC: O(n) for char array and result string.

class Solution {
    public String reverseOnlyLetters(String s) {
        char[] str = s.toCharArray();
        int start = 0, end = str.length - 1;
        while (start < end) {
            if (Character.isLetter(str[start])) {
                if (Character.isLetter(str[end])) {
                    char temp = str[start];
                    str[start] = str[end];
                    str[end] = temp;
                    start++;
                    end--;
                } else {
                    end--;
                }
            } else {
                start++;
            }
        }
        return new String(str);
    }
}
