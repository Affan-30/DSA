class Solution {
    public boolean isValid(String word) {
        if (word.length() < 3) {
            return false;
        }

        boolean hasVowel = false;
        boolean hasConsonant = false;

        for (char c : word.toCharArray()) {
            // 1. Check if letter or digit (faster than regex)
            if (!Character.isLetterOrDigit(c)) {
                return false;
            }

            // 2. Convert to lowercase so we only check once
            char ch = Character.toLowerCase(c);

            // 3. Check if it is a letter, then sort into vowel or consonant
            if (ch >= 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) != -1) {
                    hasVowel = true;
                } else {
                    hasConsonant = true;
                }
            }
        }

        return hasVowel && hasConsonant;
    }
}
