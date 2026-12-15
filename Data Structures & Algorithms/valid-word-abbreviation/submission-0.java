class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int i = 0;
        int num = 0; 

        for (int j = 0; j < abbr.length(); j++) {
            char c = abbr.charAt(j);

            if (Character.isDigit(c)) {
                if (num == 0 && c == '0') {
                    return false;
                }
                num = num * 10 + (c - '0');
            } else {
                i += num;
                num = 0;

                if (i >= word.length() || word.charAt(i) != c) {
                    return false;
                }
                i++;
            }
        }
        return i + num == word.length();
    }
}
