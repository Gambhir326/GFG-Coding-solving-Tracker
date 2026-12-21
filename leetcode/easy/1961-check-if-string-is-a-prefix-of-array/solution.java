class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String word : words) {
            for (int m = 0; m < word.length(); m++) {
                if (i >= n || s.charAt(i) != word.charAt(m)) {
                    return false;
                }
                i++;
            }
            // Matched a non-empty prefix of k words with exact length
            if (i == n) {
                return true;
            }
        }

        return false;
    }
}