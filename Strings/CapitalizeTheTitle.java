// LeetCode 2129 - Capitalize the Title
// Approach: Lowercase every word, then uppercase its first character when word length > 2.
// TC: O(n) | SC: O(n) for the character array.

class Solution {
    public String capitalizeTitle(String title) {
        char[] chara = title.toCharArray();
        int n = chara.length;
        for (int i = 0; i < n; i++) {
            int firstindex = i;
            while (i < n && chara[i] != ' ') {
                chara[i] = Character.toLowerCase(chara[i]);
                i++;
            }
            if (i - firstindex > 2) {
                chara[firstindex] = Character.toUpperCase(chara[firstindex]);
            }
        }
        return String.valueOf(chara);
    }
}
