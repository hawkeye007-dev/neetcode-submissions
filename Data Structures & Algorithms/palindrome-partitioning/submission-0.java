class Solution {
    public List<List<String>> partition(String s) {
        int n = s.length();
        boolean[][] isPal = new boolean[n][n + 1];

        // 1. Your exact window logic: check all substrings of size 'count' from 1 to n
        int count = 1;
        while (count <= n) {
            int l = 0;
            int r = l + count;

            // Slide the window across the string
            while (r <= n) {
                String sub = s.substring(l, r);
                if (pali_check(sub)) {
                    isPal[l][r] = true;
                }
                l++;
                r++;
            }

            // Reset pointers and increase window size
            l = 0;
            r = 0;
            count++;
        }

        // 2. Stitch the valid palindromes together into complete partitions
        List<List<List<String>>> dp = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            dp.add(new ArrayList<>());
        }
        dp.get(0).add(new ArrayList<>()); // Base case for empty prefix

        for (int r = 1; r <= n; r++) {
            for (int l = 0; l < r; l++) {
                if (isPal[l][r]) {
                    String validPiece = s.substring(l, r);
                    for (List<String> prevPartition : dp.get(l)) {
                        List<String> newPartition = new ArrayList<>(prevPartition);
                        newPartition.add(validPiece);
                        dp.get(r).add(newPartition);
                    }
                }
            }
        }

        return dp.get(n);
    }

    // Your two-pointer palindrome helper method
    private boolean pali_check(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
