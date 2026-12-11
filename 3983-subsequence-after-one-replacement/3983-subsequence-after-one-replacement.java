class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }
        int NOr = 0;
        int ONEr = 0;
        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);
            if (ONEr < n && s.charAt(ONEr) == ch) {
                ONEr++;
            }
            if (NOr < n) {
                ONEr = Math.max(ONEr, Math.min(n, NOr + 1));
            }
            if (ONEr == n) {
                return true;
            }
            if (NOr < n && s.charAt(NOr) == ch) {
                NOr++;
            }
        }
        return ONEr == n;
    }
}