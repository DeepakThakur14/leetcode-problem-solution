class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();
        int n = t.length();

        if (m > n) return false;

        int[] prefix = new int[m + 1];
        int[] suffix = new int[m + 1];

        // Calculate earliest positions for prefixes
        prefix[0] = 0;

        for (int i = 0; i < m; i++) {

            int j = prefix[i];

            while (j < n && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            prefix[i + 1] = (j == n) ? n + 1 : j + 1;
        }

        // Already a subsequence
        if (prefix[m] <= n) return true;

        // Calculate latest positions for suffixes
        suffix[m] = n;

        int j = n - 1;

        for (int i = m - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            suffix[i] = j;
            j--;
        }

        // Try replacing each character
        for (int i = 0; i < m; i++) {

            int left = prefix[i];
            int right = suffix[i + 1];

            // At least one position must be available
            // between the matched prefix and suffix
            if (left < right) {
                return true;
            }
        }

        return false;
    }
}