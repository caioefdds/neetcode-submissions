class Solution {
    private Map<Character, Character> parenthesisPair = Map.of(
        ')', '(',
        ']', '[',
        '}', '{'
    );
    public boolean isValid(String s) {
        Stack<Character> letterStack = new Stack<>();

        for (char letter : s.toCharArray()) {
            if (!parenthesisPair.containsKey(letter)) {
                letterStack.add(letter);
                continue;
            }

            if (letterStack.isEmpty() || letterStack.pop() != parenthesisPair.get(letter).charValue()) return false;
        }

        return letterStack.isEmpty();
    }
}
