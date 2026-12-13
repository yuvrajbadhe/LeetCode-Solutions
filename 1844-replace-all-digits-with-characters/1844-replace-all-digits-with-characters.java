class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = 1; i < sb.length(); i = i + 2) {
            char ch1 = sb.charAt(i - 1);
            char ch2 = sb.charAt(i);
            int num1 = ch2 - '0';
            int num2 = (int) ch1;
            char ans = (char) (num1 + num2);
            sb.setCharAt(i, ans);
        }
        return sb.toString();
    }
}