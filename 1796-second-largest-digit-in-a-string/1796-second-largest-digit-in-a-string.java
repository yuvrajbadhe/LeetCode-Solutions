class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < '0' || ch > '9') {
                continue;
            }
            int value = ch - '0';
            if (value > max1) {
                max2 = max1;
                max1 = value;
            } else if (value < max1 && value > max2) {
                max2 = value;
            }
        }
        return max2;
    }
}