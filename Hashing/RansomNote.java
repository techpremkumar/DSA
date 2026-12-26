public class RansomNote {
    // LeetCode 383: lowercase English letters.
    // A frequency array avoids the extra overhead of a HashMap.
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] frequency = new int[26];

        for (char ch : magazine.toCharArray()) {
            frequency[ch - 'a']++;
        }

        for (char ch : ransomNote.toCharArray()) {
            frequency[ch - 'a']--;

            if (frequency[ch - 'a'] < 0) {
                return false;
            }
        }

        return true;
    }

    // TC: O(n + m), SC: O(1) — fixed array of 26 entries.
}
