class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int n = word.length(), m = abbr.length();
        if (m > n) return false;

        int i = 0, num = 0;
        for (int j = 0; j < m; j++) {
            char c = abbr.charAt(j);
            if (c <= '9') { // faster than (c >= '0' && c <= '9') since inputs are only digits & 'a'-'z'
                if (num == 0 && c == '0') return false;
                num = num * 10 + (c - '0');
            } else {
                i += num;
                num = 0;
                if (i >= n || word.charAt(i++) != c) return false;
            }
        }
        return i + num == n;
    }
}
