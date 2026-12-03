class Solution {
    public boolean isPalindrome(String s) {
        String formatedWord = s.replaceAll("[^a-zA-Z0-9]", "");

        int left = 0;
        int right = formatedWord.length() - 1;

        while (right > left) {
            char leftLetter = Character.toLowerCase(formatedWord.charAt(left));
            char rightLetter = Character.toLowerCase(formatedWord.charAt(right));

            if (leftLetter != rightLetter) return false;

            right--;
            left++;
        }

        return true;
    }
}
