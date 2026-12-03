class Solution {
    public boolean isAnagram(String s, String t) {
        int[] wordMapping1 = new int[26];
        int[] wordMapping2 = new int[26];

        for (char letter : s.toCharArray()) {
            wordMapping1[letter - 'a'] += 1;
        }

        for (char letter : t.toCharArray()) {
            wordMapping2[letter - 'a'] += 1;
        }

        return Arrays.equals(wordMapping1, wordMapping2);
    }
}
