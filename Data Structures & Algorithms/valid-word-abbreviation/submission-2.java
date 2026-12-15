class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int n = word.length();
        int m = abbr.length();

        // Early exit: abbreviation can never be longer than the word
        if (m > n) {
            return false;
        }

        int i = 0;
        int num = 0;

        for (int j = 0; j < m; j++) {
            char c = abbr.charAt(j);

            if (c >= '0' && c <= '9') {
                if (num == 0 && c == '0') {
                    return false;
                }
                num = num * 10 + (c - '0');

                // Early exit: prevents overflow and stops as soon as skip exceeds word
                if (i + num > n) {
                    return false;
                }
            } else {
                i += num;
                num = 0;

                if (i >= n || word.charAt(i) != c) {
                    return false;
                }
                i++;
            }
        }

        return i + num == n;
    }
}
