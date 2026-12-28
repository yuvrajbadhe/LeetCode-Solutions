class Solution {
    public String multiply(String num1, String num2) {
        int l1 = num1.length();
        int l2 = num2.length();
        int[] product = new int[l1 + l2];
        for (int i = l1 - 1; i >= 0; i--) {
            int n1 = num1.charAt(i) - '0';
            for (int j = l2 - 1; j >= 0; j--) {
                int n2 = num2.charAt(j) - '0';
                int sum = n1 * n2 + product[i + j + 1];
                product[i + j] += sum / 10;
                product[i + j + 1] = sum % 10;
            }
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < product.length; i++) {
            if (!(ans.length() == 0 && product[i] == 0)) {
                ans.append(product[i]);
            }
        }
        return ans.length() == 0 ? "0" : ans.toString();
    }
}